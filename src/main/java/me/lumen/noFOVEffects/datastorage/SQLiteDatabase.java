package me.lumen.noFOVEffects.datastorage;

import me.lumen.noFOVEffects.NoFOVEffects;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

final class SQLiteDatabase extends Database {
    SQLiteDatabase() throws SQLException {}

    @Override
    Connection createConnection() throws SQLException {
        File file = new File(NoFOVEffects.get().getDataFolder(), "data.db");
        return DriverManager.getConnection("jdbc:sqlite:" + file.getAbsolutePath());
    }

    @Contract(pure = true)
    @Override
    @NotNull
    String getDatabaseType() {
        return "sqlite";
    }

    @Override
    void setUUID(@NotNull UUID uuid, @NotNull PreparedStatement statement) throws SQLException {
        statement.setString(1, uuid.toString());
    }
}
