package org.example.task1;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteById extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите ID студента для удаления: ");
        int sid;
        try {
            sid = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        String query = "DELETE FROM " + tablename + " WHERE student_id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, sid);
        int affected = stmt.executeUpdate();

        if (affected > 0) {
            System.out.println("Удалено записей: " + affected);
        } else {
            System.out.println("Студент с ID " + sid + " не найден.");
        }
    }
}