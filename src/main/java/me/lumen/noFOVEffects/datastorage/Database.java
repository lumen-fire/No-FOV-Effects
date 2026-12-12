package me.lumen.noFOVEffects.datastorage;

import me.lumen.noFOVEffects.NoFOVEffects;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.UUID;

public abstract class Database {
    private static final HashMap<UUID, Float> cache = new HashMap<>();
    private static Database database;

    private final Connection connection = createConnection();
    private final String SET_SPRINT_MODIFIER = readStatement("set");
    private final String READ_SPRINT_MODIFIER = readStatement("read");

    protected Database() throws SQLException {}

    public static Database get() {
        if (database != null) return database;
        String databaseType = NoFOVEffects.get().getConfig().getString("database.type", "SQLITE");

        //I might want to add support for more databases at some point
        try {
            database = switch (databaseType) {
                case "SQLITE" -> new SQLiteDatabase();
                case "POSTGRES" -> new PostgreSQLDatabase();
                case "MYSQL" -> new MySQLDatabase();
                case "MARIADB" -> new MariaDB();
                default -> throw new IllegalArgumentException("Unknown database type: " + databaseType);
            };
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return database;
    }

    abstract Connection createConnection() throws SQLException;

    abstract String getDatabaseType();

    /**
     * Set the UUID in the SQL statement. The index should always be 1.
     * @param uuid the UUID of the player
     * @param statement the statement to set the UUID in
     */
    abstract void setUUID(UUID uuid, PreparedStatement statement) throws SQLException;

    public final void createTable(){
        String sql = readStatement("createTable");
        run(() -> connection.createStatement().execute(sql));
    }

    public final void setSprintModifier(@NotNull Player player, float modifier){
        UUID uuid = player.getUniqueId();
        cache.put(uuid, modifier);
        run(() -> {
            PreparedStatement statement = connection.prepareStatement(SET_SPRINT_MODIFIER);

            setUUID(uuid, statement);
            statement.setFloat(2, modifier);
            statement.executeUpdate();
        });
    }

    public final void cacheSprintModifier(@NotNull Player player){
        UUID uuid = player.getUniqueId();
        run(() -> {
           PreparedStatement statement = connection.prepareStatement(READ_SPRINT_MODIFIER);
           setUUID(uuid, statement);

            ResultSet result = statement.executeQuery();
            if (!result.next()) return;
            float modifier = result.getFloat("modifier");
            cache.put(uuid, modifier);
        });
    }

    public final void unCacheSprintModifier(@NotNull Player player){
        cache.remove(player.getUniqueId());
    }

    public final float getSprintModifier(@NotNull Player player){
        UUID uuid = player.getUniqueId();
        //not using HashMap#getOrDefault so the default sprint modifier doesn't have to be read when not needed to
        if (!cache.containsKey(uuid)){
            return NoFOVEffects.get().defaultSprintModifier();
        } else {
            return cache.get(uuid);
        }
    }

    private @NotNull String readStatement(String resource){
        String path = "sql/" + getDatabaseType() + "/" + resource + ".sql";
        InputStream inputStream = NoFOVEffects.get().getResource(path);
        if (inputStream == null){
            throw new IllegalArgumentException("Resource not found: " + path);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            StringBuilder sql = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                sql.append(line).append("\n");
            }

            return sql.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void run(DatabaseTask task){
        Bukkit.getScheduler().runTaskAsynchronously(NoFOVEffects.get(), () -> {
            try {
                task.run();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
