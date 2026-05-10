package org.example.task1;

import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable extends InformSystem {
    protected static void main() throws SQLException {
        Statement stmt = con.createStatement();
        String query = "CREATE TABLE IF NOT EXISTS " + tablename + " (" +
                "id SERIAL PRIMARY KEY, " +
                "student_id INTEGER, " +
                "direction VARCHAR(100), " +
                "fio VARCHAR(100), " +
                "student_group VARCHAR(50))";
        stmt.executeUpdate(query);
        System.out.println("Таблица '" + tablename + "' создана (или уже существовала).");
    }
}