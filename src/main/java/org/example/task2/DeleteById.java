package org.example.task2;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteById extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Из какого списка удалять? (1 — int, 2 — string): ");
        String choice = scan.nextLine().trim();
        String table;
        if ("1".equals(choice)) {
            table = tableInts;
        } else if ("2".equals(choice)) {
            table = tableStrings;
        } else {
            System.out.println("Неверный выбор.");
            return;
        }

        System.out.print("Введите ID элемента для удаления: ");
        int id;
        try {
            id = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        String query = "DELETE FROM " + table + " WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, id);
        int affected = stmt.executeUpdate();

        if (affected > 0) {
            System.out.println("Удалено записей: " + affected + " из таблицы " + table);
        } else {
            System.out.println("Элемент с ID " + id + " не найден в таблице " + table);
        }
    }
}