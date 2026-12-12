import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/** Сравнивает ArrayList и LinkedList для четырёх типовых операций. */
public class CollectionPerformance {
    private static volatile long resultSink;

    public static void main(String[] args) {
        final int appendSize = 200_000;
        final int editSize = 15_000;
        final int searchSize = 30_000;
        final int searchRepeats = 500;

        System.out.println("Время указано в миллисекундах; результаты зависят от компьютера и JVM.\n");
        System.out.printf("%-28s %14s %14s%n", "Операция", "ArrayList", "LinkedList");
        System.out.println("------------------------------------------------------------");

        long arrayAdd = time(() -> {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < appendSize; i++) list.add(i);
            resultSink += list.size();
        });
        long linkedAdd = time(() -> {
            List<Integer> list = new LinkedList<>();
            for (int i = 0; i < appendSize; i++) list.add(i);
            resultSink += list.size();
        });
        print("Добавление в конец (" + appendSize + ")", arrayAdd, linkedAdd);

        long arrayInsert = time(() -> {
            List<Integer> list = filledArrayList(editSize);
            for (int i = 0; i < 2_000; i++) list.add(list.size() / 2, -i);
            resultSink += list.size();
        });
        long linkedInsert = time(() -> {
            List<Integer> list = filledLinkedList(editSize);
            for (int i = 0; i < 2_000; i++) list.add(list.size() / 2, -i);
            resultSink += list.size();
        });
        print("Вставка в середину (2 000 раз)", arrayInsert, linkedInsert);

        long arrayDelete = time(() -> {
            List<Integer> list = filledArrayList(editSize);
            for (int i = 0; i < 2_000; i++) list.remove(list.size() / 2);
            resultSink += list.size();
        });
        long linkedDelete = time(() -> {
            List<Integer> list = filledLinkedList(editSize);
            for (int i = 0; i < 2_000; i++) list.remove(list.size() / 2);
            resultSink += list.size();
        });
        print("Удаление из середины (2 000 раз)", arrayDelete, linkedDelete);

        long arraySearch = time(() -> {
            List<Integer> list = filledArrayList(searchSize);
            long found = 0;
            for (int i = 0; i < searchRepeats; i++) if (list.contains(i * 37 % searchSize)) found++;
            resultSink += found;
        });
        long linkedSearch = time(() -> {
            List<Integer> list = filledLinkedList(searchSize);
            long found = 0;
            for (int i = 0; i < searchRepeats; i++) if (list.contains(i * 37 % searchSize)) found++;
            resultSink += found;
        });
        print("Поиск contains() (" + searchRepeats + " раз)", arraySearch, linkedSearch);
    }

    private static ArrayList<Integer> filledArrayList(int size) {
        ArrayList<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) list.add(i);
        return list;
    }

    private static LinkedList<Integer> filledLinkedList(int size) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < size; i++) list.add(i);
        return list;
    }

    private static long time(Runnable action) {
        long start = System.nanoTime();
        action.run();
        return (System.nanoTime() - start) / 1_000_000;
    }

    private static void print(String operation, long arrayTime, long linkedTime) {
        System.out.printf("%-28s %14d %14d%n", operation, arrayTime, linkedTime);
    }
}
