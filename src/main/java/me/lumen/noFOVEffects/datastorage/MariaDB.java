package me.lumen.noFOVEffects.datastorage;

import me.lumen.noFOVEffects.NoFOVEffects;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

final class MariaDB extends Database{
    MariaDB() throws SQLException {}

    @Override
    Connection createConnection() throws SQLException {
        //Yes, the default database being called mysql is on purpose, mariadb and mysql share default databases
        String url = "jdbc:mariadb://" + NoFOVEffects.get().getConfig().getString("database.url", "localhost:3306/mysql");
        String username = NoFOVEffects.get().getConfig().getString("database.username", "root");
        String password = NoFOVEffects.get().getConfig().getString("database.password", "");
        return DriverManager.getConnection(url, username, password);
    }

    @Contract(pure = true)
    @Override
    @NotNull
    String getDatabaseType() {
        return "mariadb";
    }

    @Override
    void setUUID(UUID uuid, @NotNull PreparedStatement statement) throws SQLException {
        statement.setObject(1, uuid);
    }
}
