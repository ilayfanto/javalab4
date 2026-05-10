package org.example.task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class Listik {

    // Размеры списков жёстко заданы в условии
    public static final int RANDOM_SIZE = 1000;
    public static final int INPUT_SIZE = 10;


    protected List<Integer> random() {
        List<Integer> list = new ArrayList<>();
        Random rnd = new Random();

        for (int i = 0; i < RANDOM_SIZE; i++) {
            // nextInt(1000) даёт случайное число от 0 до 999
            // Можно расширить диапазон или добавить отрицательные —
            // тут просто 0..999 для удобства
            list.add(rnd.nextInt(1000));
        }
        return list;
    }


    protected List<String> input(Scanner scan) {
        List<String> list = new ArrayList<>();
        scan.nextLine(); // очистка буфера

        System.out.println("Введите " + INPUT_SIZE + " строк:");
        for (int i = 1; i <= INPUT_SIZE; i++) {
            System.out.print("Строка " + i + ": ");
            list.add(scan.nextLine());
        }
        return list;
    }


    public ListikResult generate(Scanner scan) {
        List<Integer> ints = random();
        List<String> strs = input(scan);
        return new ListikResult(ints, strs);
    }


    public record ListikResult(List<Integer> intList, List<String> stringList) {}
}