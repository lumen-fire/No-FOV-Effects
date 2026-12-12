package me.lumen.noFOVEffects.datastorage;

import java.sql.SQLException;

interface DatabaseTask {
    void run() throws SQLException;
}
