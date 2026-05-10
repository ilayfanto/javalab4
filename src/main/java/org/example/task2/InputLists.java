package org.example.task2;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class InputLists extends InformSystem {
    protected static void main() throws SQLException {
        // Очищаем старые данные перед новой генерацией

        Statement stmt = con.createStatement();
        stmt.executeUpdate("DELETE FROM " + tableInts);
        stmt.executeUpdate("DELETE FROM " + tableStrings);

        // Создаём экземпляр Listik и получаем оба списка
        Listik listik = new Listik();
        Listik.ListikResult result = listik.generate(scan);

        List<Integer> ints = result.intList();
        List<String> strs = result.stringList();

        // Сохраняем int-список (1000 значений) — пакетная вставка для скорости
        String q1 = "INSERT INTO " + tableInts + " (value) VALUES (?)";
        try (PreparedStatement ps = con.prepareStatement(q1)) {
            for (Integer v : ints) {
                ps.setInt(1, v);
                ps.addBatch(); // добавляем в пакет
            }
            ps.executeBatch(); // выполняем все INSERT одним запросом
        }

        // Сохраняем String-список (10 значений)
        String q2 = "INSERT INTO " + tableStrings + " (value) VALUES (?)";
        try (PreparedStatement ps = con.prepareStatement(q2)) {
            for (String v : strs) {
                ps.setString(1, v);
                ps.addBatch();
            }
            ps.executeBatch();
        }

        // Выводим результат: первые 10 int + все 10 строк
        System.out.println("\n=== Список int (первые 20 из " + ints.size() + ") ===");
        for (int i = 0; i < Math.min(20, ints.size()); i++) {
            System.out.printf("%5d", ints.get(i));
            if ((i + 1) % 10 == 0) System.out.println();
        }
        System.out.println("...");

        System.out.println("\n=== Список String (все " + strs.size() + ") ===");
        for (int i = 0; i < strs.size(); i++) {
            System.out.println((i + 1) + ". " + strs.get(i));
        }

        System.out.println("\n(оба списка сохранены в БД)");
    }
}