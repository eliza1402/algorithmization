import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        Random rand = new Random();
        for (int i = 0; i < 23; i++) {
            list.addLast(rand.nextInt(201) - 100); // [-100; 100]
        }

        System.out.println("Исходный список: " + list);

        int removedNegatives = list.removeIf(x -> x < 0);
        if (removedNegatives == 0) {
            if (list.size() >= 10) {
                int removed = list.remove(9); // 10-й элемент (индекс 9)
                System.out.println("Отрицательных нет, удалён 10-й элемент: " + removed);
            } else {
                System.out.println("Список содержит меньше 10 элементов, удаление невозможно.");
            }
        } else {
            System.out.println("Удалено отрицательных элементов: " + removedNegatives);
        }

        System.out.println("Результирующий список: " + list);
    }
}
