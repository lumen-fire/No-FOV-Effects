package me.lumen.noFOVEffects.datastorage;

import me.lumen.noFOVEffects.NoFOVEffects;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

final class PostgreSQLDatabase extends Database{
    PostgreSQLDatabase() throws SQLException {}

    @Override
    Connection createConnection() throws SQLException {
        String url = "jdbc:postgresql://" + NoFOVEffects.get().getConfig().getString("database.url", "localhost:5432/postgres");
        String username = NoFOVEffects.get().getConfig().getString("database.username", "postgres");
        String password = NoFOVEffects.get().getConfig().getString("database.password", "postgres");
        return DriverManager.getConnection(url, username, password);
    }

    @Contract(pure = true)
    @Override
    @NotNull
    String getDatabaseType() {
        return "postgres";
    }

    @Override
    void setUUID(UUID uuid, @NotNull PreparedStatement statement) throws SQLException {
        statement.setObject(1, uuid);
    }
}
