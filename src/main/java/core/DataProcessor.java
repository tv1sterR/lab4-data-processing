package core;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DataProcessor {

    /**
     * ВАРИАНТ 7:
     * Возвращает элементы, которые есть только в одном из списков
     * (но не в обоих одновременно).
     * ({ 2, 3, 7, 0, 8 }, { -1, 3, 7, -5, -8 }) → { 2, 0, 8, -1, -5, -8 }
     */
    public static List<Integer> processVariant7(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();

        Set<Integer> set1 = new HashSet<>(list1);
        Set<Integer> set2 = new HashSet<>(list2);

        for (Integer x : list1) {
            if (!set2.contains(x)) {
                result.add(x);
            }
        }

        for (Integer x : list2) {
            if (!set1.contains(x)) {
                result.add(x);
            }
        }

        return result;
    }

    // Шаг 1: строки → числа (с обработкой ошибок)
    public static List<Integer> parseStringsToInts(String[] lines) {
        List<Integer> result = new ArrayList<>();
        if (lines == null) return result;

        for (String line : lines) {
            if (line == null) continue;
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;
            try {
                int value = Integer.parseInt(trimmed);
                result.add(value);
            } catch (NumberFormatException e) {
                // некорректные строки игнорируем
            }
        }
        return result;
    }

    // Шаг 3: числа → строки
    public static String[] intsToStrings(List<Integer> list) {
        String[] arr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = String.valueOf(list.get(i));
        }
        return arr;
    }

    /**
     * Универсальный конвейер:
     * 1) строки → числа
     * 2) делим на два списка
     * 3) processVariant7
     * 4) числа → строки
     */
    public static String[] processPipeline(String[] inputLines) {
        List<Integer> all = parseStringsToInts(inputLines);

        int mid = all.size() / 2;
        List<Integer> list1 = new ArrayList<>(all.subList(0, mid));
        List<Integer> list2 = new ArrayList<>(all.subList(mid, all.size()));

        List<Integer> processed = processVariant7(list1, list2);

        return intsToStrings(processed);
    }
}
