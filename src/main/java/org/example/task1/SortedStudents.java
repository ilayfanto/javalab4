package org.example.task1;

import java.util.Comparator;
import java.util.Scanner;


public class SortedStudents extends Students {


    @Override
    public void inputAndDisplay(Scanner scan) {
        // Сначала вызываем метод родителя — он введёт студентов и выведет без сортировки
        super.inputAndDisplay(scan);

        // Теперь сортируем список по фамилии (первое слово в ФИО)

        studentList.sort(Comparator.comparing(this::extractLastName));

        // Выводим отсортированный список
        System.out.println("\n=== Список студентов (отсортированный по фамилии) ===");
        printTable();
    }


    private String extractLastName(Student s) {
        String fio = s.getFio();
        if (fio == null) return "";
        int spaceIdx = fio.indexOf(' ');
        if (spaceIdx == -1) return fio;
        return fio.substring(0, spaceIdx);
    }
}