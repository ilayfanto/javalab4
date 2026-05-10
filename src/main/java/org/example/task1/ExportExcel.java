package org.example.task1;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExportExcel extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите имя файла (например, students.xlsx): ");
        String fileName = scan.nextLine();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Students");

        // Жирные заголовки
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle boldStyle = workbook.createCellStyle();
        boldStyle.setFont(boldFont);

        String[] headers = {"ID", "Направление", "ФИО", "Группа"};
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell c = headerRow.createCell(i);
            c.setCellValue(headers[i]);
            c.setCellStyle(boldStyle);
        }

        // Сортируем по фамилии прямо в SQL
        // Используем split_part — берёт первое слово до пробела (фамилию)
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(
                "SELECT * FROM " + tablename + " ORDER BY split_part(fio, ' ', 1)");

        int rowIdx = 1;
        // Вывод в консоль
        System.out.printf("%n%-4s | %-30s | %-30s | %-10s%n",
                "ID", "Направление", "ФИО", "Группа");
        System.out.println("-".repeat(85));

        while (rs.next()) {
            int sid = rs.getInt("student_id");
            String direction = rs.getString("direction");
            String fio = rs.getString("fio");
            String group = rs.getString("student_group");

            // Запись в Excel
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(sid);
            row.createCell(1).setCellValue(direction);
            row.createCell(2).setCellValue(fio);
            row.createCell(3).setCellValue(group);

            // Вывод в консоль
            System.out.printf("%-4d | %-30s | %-30s | %-10s%n",
                    sid, direction, fio, group);
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            workbook.write(fos);
            workbook.close();
            System.out.println("\nДанные успешно экспортированы в файл: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }
}