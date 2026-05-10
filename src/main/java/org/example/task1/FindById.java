package org.example.task1;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FindById extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите ID студента: ");
        int sid;
        try {
            sid = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        // PreparedStatement — защита от SQL-инъекций (Лекция №3)
        String query = "SELECT * FROM " + tablename + " WHERE student_id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, sid);
        ResultSet rs = stmt.executeQuery();

        boolean found = false;
        while (rs.next()) {
            if (!found) {
                System.out.printf("%n%-4s | %-30s | %-30s | %-10s%n",
                        "ID", "Направление", "ФИО", "Группа");
                System.out.println("-".repeat(85));
                found = true;
            }
            System.out.printf("%-4d | %-30s | %-30s | %-10s%n",
                    rs.getInt("student_id"),
                    rs.getString("direction"),
                    rs.getString("fio"),
                    rs.getString("student_group"));
        }

        if (!found) {
            System.out.println("Студент с ID " + sid + " не найден.");
        }
    }
}