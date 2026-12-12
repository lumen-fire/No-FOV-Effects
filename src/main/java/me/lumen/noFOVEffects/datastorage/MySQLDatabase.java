package me.lumen.noFOVEffects.datastorage;

import me.lumen.noFOVEffects.NoFOVEffects;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

final class MySQLDatabase extends Database{
    MySQLDatabase() throws SQLException {}

    @Override
    Connection createConnection() throws SQLException {
        String url = "jdbc:mysql://" + NoFOVEffects.get().getConfig().getString("database.url", "localhost:3306/mysql");
        String username = NoFOVEffects.get().getConfig().getString("database.username", "root");
        String password = NoFOVEffects.get().getConfig().getString("database.password", "");
        return DriverManager.getConnection(url, username, password);
    }

    @Contract(pure = true)
    @Override
    @NotNull
    String getDatabaseType() {
        return "mysql";
    }

    @Override
    void setUUID(UUID uuid, @NotNull PreparedStatement statement) throws SQLException {
        statement.setBytes(1, toBytes(uuid));
    }

    private static byte @NotNull [] toBytes(@NotNull UUID uuid){
        ByteBuffer buffer = ByteBuffer.allocate(16);
        buffer.putLong(uuid.getMostSignificantBits());
        buffer.putLong(uuid.getLeastSignificantBits());
        return buffer.array();
    }
}
