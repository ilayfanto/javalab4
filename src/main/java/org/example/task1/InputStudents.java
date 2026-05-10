package org.example.task1;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InputStudents extends InformSystem {
    protected static void main() throws SQLException {
        // Вызываем метод (полиморфно — выполнится переопределённый в SortedStudents)
        students.inputAndDisplay(scan);

        // После ввода — сохраняем отсортированный список в БД

        String query = "INSERT INTO " + tablename +
                " (student_id, direction, fio, student_group) VALUES (?, ?, ?, ?)";

        for (Students.Student s : students.getStudentList()) {
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, s.getId());
            stmt.setString(2, s.getDirection());
            stmt.setString(3, s.getFio());
            stmt.setString(4, s.getGroup());
            stmt.executeUpdate();
        }

        System.out.println("\n(сохранено в БД: " + students.getStudentList().size() + " студентов)");
    }
}