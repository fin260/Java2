package pr2.extra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;

/** Учебное сравнение четырёх операций ArrayList и LinkedList. */
public final class Task5CollectionPerformance {
    private static volatile long resultSink;

    public static void main(String[] args) {
        final int appendSize = 200_000;
        final int editSize = 15_000;
        final int searchSize = 30_000;
        final int searchRepeats = 500;

        System.out.println("Медиана пяти замеров в миллисекундах (после двух прогревов).");
        System.out.printf("%-33s %14s %14s%n", "Операция", "ArrayList", "LinkedList");
        System.out.println("-----------------------------------------------------------------");

        double arrayAdd = time(ArrayList::new, list -> {
            for (int i = 0; i < appendSize; i++) list.add(i);
            return list.size();
        });
        double linkedAdd = time(LinkedList::new, list -> {
            for (int i = 0; i < appendSize; i++) list.add(i);
            return list.size();
        });
        print("Добавление в конец (200 000)", arrayAdd, linkedAdd);

        double arrayInsert = time(() -> filledArrayList(editSize), list -> {
            for (int i = 0; i < 2_000; i++) list.add(list.size() / 2, -i);
            return list.size();
        });
        double linkedInsert = time(() -> filledLinkedList(editSize), list -> {
            for (int i = 0; i < 2_000; i++) list.add(list.size() / 2, -i);
            return list.size();
        });
        print("Вставка в середину (2 000)", arrayInsert, linkedInsert);

        double arrayDelete = time(() -> filledArrayList(editSize), list -> {
            for (int i = 0; i < 2_000; i++) list.remove(list.size() / 2);
            return list.size();
        });
        double linkedDelete = time(() -> filledLinkedList(editSize), list -> {
            for (int i = 0; i < 2_000; i++) list.remove(list.size() / 2);
            return list.size();
        });
        print("Удаление из середины (2 000)", arrayDelete, linkedDelete);

        double arraySearch = time(() -> filledArrayList(searchSize),
                list -> search(list, searchRepeats, searchSize));
        double linkedSearch = time(() -> filledLinkedList(searchSize),
                list -> search(list, searchRepeats, searchSize));
        print("Поиск contains() (500)", arraySearch, linkedSearch);
    }

    private static long search(List<Integer> list, int repeats, int size) {
        long found = 0;
        for (int i = 0; i < repeats; i++) if (list.contains(i * 37 % size)) found++;
        return found;
    }

    private static List<Integer> filledArrayList(int size) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) list.add(i);
        return list;
    }

    private static List<Integer> filledLinkedList(int size) {
        List<Integer> list = new LinkedList<>();
        for (int i = 0; i < size; i++) list.add(i);
        return list;
    }

    private static double time(Supplier<List<Integer>> setup, ToLongFunction<List<Integer>> action) {
        long[] measurements = new long[5];
        for (int trial = 0; trial < 7; trial++) {
            List<Integer> list = setup.get(); // подготовка не входит в замер
            long start = System.nanoTime();
            long result = action.applyAsLong(list);
            long nanos = System.nanoTime() - start;
            resultSink += result; // не даём отбросить результат работы
            if (trial >= 2) measurements[trial - 2] = nanos;
        }
        Arrays.sort(measurements);
        return measurements[2] / 1_000_000.0;
    }

    private static void print(String operation, double arrayTime, double linkedTime) {
        System.out.printf("%-33s %14.3f %14.3f%n", operation, arrayTime, linkedTime);
    }
}
