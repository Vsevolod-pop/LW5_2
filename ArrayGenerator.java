import java.util.Arrays;
import java.util.Random;

public class ArrayGenerator {
    private static final Random rand = new Random();

    // Генерация массива случайных чисел
    public static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10000); // числа от 0 до 9999
        }
        return arr;
    }

    // Сортировка массива
    public static void sortArray(int[] arr) {
        Arrays.sort(arr);
    }
}
