import java.util.Random;

/**
 * Лабораторна робота №1
 * Варіант 5 (N = 5), метод сортування: бульбашкове сортування
 */
public class Main {

    static final int N = 5;

    public static void main() {
        // Розмір масиву 10^5 = 100 000
        int size1 = 100_000;
        int upperBound = 100_000 + N * 1000; // 105 000
        int[] arr1 = generateArray(size1, upperBound);

        System.out.println("=== Пункт 1: Масив згенерувано (" + size1 + " елементів) ===");
        System.out.print("Перші 10 елементів масиву: ");
        printArraySlice(arr1, 10);



        int lowRange = N;
        int highRange = 2 * N;
        int count = countInRange(arr1, lowRange, highRange);
        System.out.println("\n=== Пункт 2 ===");
        System.out.println("Кількість елементів у діапазоні [" + lowRange + ", " + highRange + "] = " + count);



        int target = 1000 + N; // 1005
        int index = findFirstIndex(arr1, target);
        System.out.println("\n=== Пункт 3 ===");
        System.out.println("Шуканий елемент: " + target);
        System.out.println("Найменший індекс елементу у невпорядкованому масиві: " + index);



        System.out.println("\n=== Пункт 4: Сортування бульбашкою (може зайняти кілька секунд...) ===");
        int[] arr1ForSort = arr1.clone();

        long startTime1 = System.nanoTime();
        long comparisons1 = bubbleSort(arr1ForSort);
        long endTime1 = System.nanoTime();
        long sortTime1 = endTime1 - startTime1;

        System.out.print("Перші 10 елементів відсортованого масиву: ");
        printArraySlice(arr1ForSort, 10);
        System.out.println("Час сортування " + size1 + " елементів: " + String.format("%.2f", sortTime1 / 1_000_000.0) + " мс");
        System.out.println("Кількість операцій порівняння: " + comparisons1);



        int size2 = size1 * 2; // 200 000
        System.out.println("\n=== Пункт 5: Масив подвійного розміру (" + size2 + " елементів) ===");
        int[] arr2 = generateArray(size2, upperBound);

        System.out.println("Сортування масиву на 200 000 елементів (зачекайте)...");
        long startTime2 = System.nanoTime();
        long comparisons2 = bubbleSort(arr2);
        long endTime2 = System.nanoTime();
        long sortTime2 = endTime2 - startTime2;

        System.out.println("Час сортування " + size2 + " елементів: " + String.format("%.2f", sortTime2 / 1_000_000.0) + " мс");
        System.out.println("Кількість операцій порівняння: " + comparisons2);

        System.out.println("\nПорівняння:");
        double ratioTime = (double) sortTime2 / sortTime1;
        double ratioComp = (double) comparisons2 / comparisons1;
        System.out.println("Відношення часу (200k / 100k): " + String.format("%.2f", ratioTime) + " разів");
        System.out.println("Відношення кількості порівнянь: " + String.format("%.2f", ratioComp) + " разів");



        System.out.println("\n=== Пункт 6: Бінарний пошук у відсортованому масиві ===");

        long[] linearResult = linearSearchWithCount(arr1, target);
        long[] binaryResult = binarySearchWithCount(arr1ForSort, target);

        System.out.println("Лінійний пошук (невпорядкований масив): порівнянь = " + linearResult[1]);
        System.out.println("Бінарний пошук (впорядкований масив): порівнянь = " + binaryResult[1]);
    }

    static int[] generateArray(int size, int upperBound) {
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(upperBound);
        }
        return array;
    }

    // Виводить лише шматочок масиву, щоб не засмічувати консоль
    static void printArraySlice(int[] array, int count) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < Math.min(array.length, count); i++) {
            sb.append(array[i]).append(", ");
        }
        sb.append("...]");
        System.out.println(sb);
    }

    static int countInRange(int[] array, int low, int high) {
        int count = 0;
        for (int value : array) {
            if (value >= low && value <= high) count++;
        }
        return count;
    }

    static int findFirstIndex(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) return i;
        }
        return -1;
    }

    static long bubbleSort(int[] array) {
        long comparisons = 0;
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return comparisons;
    }

    static long[] linearSearchWithCount(int[] array, int target) {
        long comparisons = 0;
        for (int i = 0; i < array.length; i++) {
            comparisons++;
            if (array[i] == target) return new long[]{i, comparisons};
        }
        return new long[]{-1, comparisons};
    }

    static long[] binarySearchWithCount(int[] sortedArray, int target) {
        long comparisons = 0;
        int left = 0;
        int right = sortedArray.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;
            if (sortedArray[mid] == target) {
                return new long[]{mid, comparisons};
            }
            comparisons++;
            if (sortedArray[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return new long[]{-1, comparisons};
    }
}