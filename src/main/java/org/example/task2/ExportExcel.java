package org.example.task2;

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
        System.out.print("Введите имя файла (например, listik.xlsx): ");
        String fileName = scan.nextLine();

        Workbook workbook = new XSSFWorkbook();

        // Стиль для жирных заголовков
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle boldStyle = workbook.createCellStyle();
        boldStyle.setFont(boldFont);

        //  Лист 1: int-значения
        Sheet intSheet = workbook.createSheet("Integers");
        Row intHeader = intSheet.createRow(0);
        Cell h1c1 = intHeader.createCell(0);
        h1c1.setCellValue("ID");
        h1c1.setCellStyle(boldStyle);
        Cell h1c2 = intHeader.createCell(1);
        h1c2.setCellValue("Значение");
        h1c2.setCellStyle(boldStyle);

        Statement stmt1 = con.createStatement();
        ResultSet rs1 = stmt1.executeQuery("SELECT * FROM " + tableInts + " ORDER BY id");
        int rowIdx = 1;
        int intCount = 0;
        while (rs1.next()) {
            Row row = intSheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(rs1.getInt("id"));
            row.createCell(1).setCellValue(rs1.getInt("value"));
            intCount++;
        }
        intSheet.autoSizeColumn(0);
        intSheet.autoSizeColumn(1);

        //  Лист 2: string-значения
        Sheet strSheet = workbook.createSheet("Strings");
        Row strHeader = strSheet.createRow(0);
        Cell h2c1 = strHeader.createCell(0);
        h2c1.setCellValue("ID");
        h2c1.setCellStyle(boldStyle);
        Cell h2c2 = strHeader.createCell(1);
        h2c2.setCellValue("Значение");
        h2c2.setCellStyle(boldStyle);

        Statement stmt2 = con.createStatement();
        ResultSet rs2 = stmt2.executeQuery("SELECT * FROM " + tableStrings + " ORDER BY id");
        rowIdx = 1;

        // Параллельно выводим в консоль
        System.out.println("\n=== Список String из БД ===");
        System.out.printf("%-4s | %-50s%n", "ID", "Значение");
        System.out.println("-".repeat(60));

        int strCount = 0;
        while (rs2.next()) {
            int id = rs2.getInt("id");
            String value = rs2.getString("value");

            Row row = strSheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(id);
            row.createCell(1).setCellValue(value);

            System.out.printf("%-4d | %-50s%n", id, value);
            strCount++;
        }
        strSheet.autoSizeColumn(0);
        strSheet.autoSizeColumn(1);

        // Краткий вывод int в консоль (1000 — много, покажем сводку)
        System.out.println("\n=== Список int из БД ===");
        System.out.println("Всего записей: " + intCount);
        System.out.println("(полный список см. в Excel-файле, лист 'Integers')");

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            workbook.write(fos);
            workbook.close();
            System.out.println("\nДанные успешно экспортированы в файл: " + fileName);
            System.out.println("(int — лист 'Integers', strings — лист 'Strings')");
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }
}