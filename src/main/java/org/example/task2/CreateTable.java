package org.example.task2;

import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable extends InformSystem {
    protected static void main() throws SQLException {
        Statement stmt = con.createStatement();

        // Таблица для int-значений
        String q1 = "CREATE TABLE IF NOT EXISTS " + tableInts + " (" +
                "id SERIAL PRIMARY KEY, " +
                "value INTEGER)";
        stmt.executeUpdate(q1);

        // Таблица для string-значений
        String q2 = "CREATE TABLE IF NOT EXISTS " + tableStrings + " (" +
                "id SERIAL PRIMARY KEY, " +
                "value TEXT)";
        stmt.executeUpdate(q2);

        System.out.println("Таблицы '" + tableInts + "' и '" + tableStrings + "' созданы.");
    }
}