package pr2.extra;

import java.util.Random;

/** Дополнительное задание 4: воспроизводимая последовательность Random. */
public final class Task4Random {
    public static void main(String[] args) {
        Random random = new Random(1000L);
        for (int i = 1; i <= 50; i++) {
            System.out.printf("%3d%s", random.nextInt(100), i % 10 == 0 ? "\n" : " ");
        }
    }
}
