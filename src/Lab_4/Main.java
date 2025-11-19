package Lab_4;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static Lab_4.StreamAPICalculations.*;

public class Main {

    public String getDescription() {
        return """
                Лабораторная работа №4 — Stream API
                Доступные методы:
                1 — Среднее значение списка чисел
                2 — Преобразовать строки в _new_UPPERCASE
                3 — Уникальные квадраты
                4 — Последний элемент коллекции
                5 — Сумма чётных чисел
                6 — Превратить список строк в Map
                """;
    }

    public String execute(int method, String input) {
        try {
            return switch (method) {
                case 1 -> "Результат: " + getAvgFromInt(parseIntList(input));
                case 2 -> "Результат: " + stringListToUpperCase(parseStringList(input));
                case 3 -> "Результат: " + getUniqueSquares(parseIntList(input));
                case 4 -> "Результат: " + getLastElemFromCollection(parseGeneric(input));
                case 5 -> "Результат: " + getSumOfEven(parseIntArray(input));
                case 6 -> "Результат: " + stringListToMap(parseStringList(input));
                default -> "Ошибка: неизвестный метод";
            };
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    private List<Integer> parseIntList(String s) {
        return Arrays.stream(s.split("[, ]+"))
                .filter(x -> !x.isEmpty())
                .map(Integer::parseInt)
                .toList();
    }

    private int[] parseIntArray(String s) {
        return Arrays.stream(s.split("[, ]+"))
                .filter(x -> !x.isEmpty())
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    private List<String> parseStringList(String s) {
        return Arrays.stream(s.split("[, ]+"))
                .filter(x -> !x.isEmpty())
                .collect(Collectors.toList());
    }

    private List<String> parseGeneric(String s) {
        return parseStringList(s);
    }
}
