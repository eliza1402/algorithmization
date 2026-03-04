import java.util.Arrays;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine(); // очистка буфера
        String line = scanner.nextLine();
        String[] parts = line.split("\\s+");
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        // Сортировка с повторениями
        int[] sorted = numbers.clone();
        Arrays.sort(sorted);
        System.out.print("Вывод1: ");
        for (int num : sorted) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Сортировка без повторений
        Set<Integer> uniqueSet = new TreeSet<>();
        for (int num : numbers) {
            uniqueSet.add(num);
        }
        System.out.print("Вывод2: ");
        for (int num : uniqueSet) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}