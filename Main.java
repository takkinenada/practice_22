package practice_22;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        System.out.print("Enter minimum value: ");
        int min = scanner.nextInt();

        System.out.print("Enter maximum value: ");
        int max = scanner.nextInt();

        System.out.println("Select sorting method:");
        System.out.println("1 - Ascending");
        System.out.println("2 - Descending");
        System.out.print("Your choice: ");
        int choice = scanner.nextInt();
        boolean ascending = (choice == 1);

        int[] originalArray = new int[size];
        for (int i = 0; i < size; i++) {
            originalArray[i] = random.nextInt((max - min) + 1) + min;
        }

        int[] arrayForQuickSort = Arrays.copyOf(originalArray, originalArray.length);

        System.out.println("\nOriginal array before sorting:");
        printArray(originalArray);

        LocalTime startQuickSort = LocalTime.now();
        quickSort(arrayForQuickSort, 0, arrayForQuickSort.length - 1, ascending);
        LocalTime endQuickSort = LocalTime.now();

        System.out.println("\nArray after Quick Sort (Швидке сортування):");
        printArray(arrayForQuickSort);

        Duration durationQuickSort = Duration.between(startQuickSort, endQuickSort);

        System.out.printf("\nШвидке сортування: %d елементів за %d мс (%d нс).\n",
                size, durationQuickSort.toMillis(), durationQuickSort.toNanos());

        scanner.close();
    }

    public static void quickSort(int[] array, int low, int high, boolean ascending) {
        if (low < high) {
            int pivotIndex = partition(array, low, high, ascending);

            quickSort(array, low, pivotIndex - 1, ascending);
            quickSort(array, pivotIndex + 1, high, ascending);
        }
    }

    private static int partition(int[] array, int low, int high, boolean ascending) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            boolean condition = ascending ? (array[j] <= pivot) : (array[j] >= pivot);

            if (condition) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    private static void printArray(int[] array) {
        if (array.length <= 50) {
            System.out.println(Arrays.toString(array));
        } else {
            System.out.print("[");
            for (int i = 0; i < 15; i++) {
                System.out.print(array[i] + ", ");
            }
            System.out.print("... ");
            for (int i = array.length - 15; i < array.length; i++) {
                System.out.print(array[i] + (i == array.length - 1 ? "" : ", "));
            }
            System.out.println("]");
        }
    }
}
