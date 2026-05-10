package org.example.task2;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ShowTables extends InformSystem {
    protected static void main() throws SQLException {
        Statement stmt = con.createStatement();
        String query = "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'";
        ResultSet rs = stmt.executeQuery(query);

        System.out.println("\nТаблицы в БД:");
        boolean hasAny = false;
        while (rs.next()) {
            System.out.println(" - " + rs.getString("table_name"));
            hasAny = true;
        }
        if (!hasAny) {
            System.out.println("(таблиц нет)");
        }
    }
}