package org.example.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Students {


    public static class Student {
        private int id;
        private String direction;
        private String fio;
        private String group;

        public Student(int id, String direction, String fio, String group) {
            this.id = id;
            this.direction = direction;
            this.fio = fio;
            this.group = group;
        }

        public int getId() { return id; }
        public String getDirection() { return direction; }
        public String getFio() { return fio; }
        public String getGroup() { return group; }
    }

    // Список студентов — protected, чтобы наследник мог к нему обращаться
    protected List<Student> studentList = new ArrayList<>();


    public void inputAndDisplay(Scanner scan) {
        scan.nextLine(); // очистка буфера

        System.out.print("Сколько студентов вводить? (минимум 7): ");
        int count;
        try {
            count = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: количество должно быть числом.");
            return;
        }
        if (count < 7) {
            System.out.println("Минимум 7 студентов. Установлено 7.");
            count = 7;
        }

        // Очищаем список перед новым вводом
        studentList.clear();

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Студент " + i + " ---");

            System.out.print("ID студента: ");
            int sid;
            try {
                sid = Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: ID должен быть числом. Пропускаю.");
                continue;
            }

            System.out.print("Направление подготовки: ");
            String direction = scan.nextLine();
            System.out.print("ФИО: ");
            String fio = scan.nextLine();
            System.out.print("Группа: ");
            String group = scan.nextLine();

            studentList.add(new Student(sid, direction, fio, group));
        }

        // Вывод в таблицу — БЕЗ сортировки (это супер-класс)
        System.out.println("\n=== Список студентов (без сортировки) ===");
        printTable();
    }


    protected void printTable() {
        System.out.printf("%-4s | %-30s | %-30s | %-10s%n",
                "ID", "Направление", "ФИО", "Группа");
        System.out.println("-".repeat(85));
        for (Student s : studentList) {
            System.out.printf("%-4d | %-30s | %-30s | %-10s%n",
                    s.getId(), s.getDirection(), s.getFio(), s.getGroup());
        }
    }

    public List<Student> getStudentList() { return studentList; }
}