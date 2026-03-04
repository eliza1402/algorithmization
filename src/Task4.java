import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        SinglyLinkedList<String> taskList = new SinglyLinkedList<>();
        // Добавляем 5 произвольных задач
        taskList.addLast("Купить продукты");
        taskList.addLast("Сделать зарядку");
        taskList.addLast("Прочитать книгу");
        taskList.addLast("Позвонить родителям");
        taskList.addLast("Написать отчёт");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nТекущие задачи: " + taskList);
            System.out.println("Выберите действие:");
            System.out.println("1 - Вывести первые N задач");
            System.out.println("2 - Удалить задачу (по названию)");
            System.out.println("3 - Добавить задачу");
            System.out.println("4 - Выход");
            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            switch (choice) {
                case 1:
                    System.out.print("Введите N: ");
                    int n = scanner.nextInt();
                    scanner.nextLine();
                    if (n > taskList.size()) {
                        System.out.println("Задач меньше, чем " + n);
                    } else {
                        System.out.println("Первые " + n + " задач:");
                        for (int i = 0; i < n; i++) {
                            System.out.println((i + 1) + ". " + taskList.get(i));
                        }
                    }
                    break;
                case 2:
                    System.out.print("Введите название задачи для удаления: ");
                    String task = scanner.nextLine();
                    // Поиск и удаление по значению (первое вхождение)
                    boolean removed = false;
                    for (int i = 0; i < taskList.size(); i++) {
                        if (taskList.get(i).equalsIgnoreCase(task)) {
                            taskList.remove(i);
                            removed = true;
                            break;
                        }
                    }
                    if (removed) {
                        System.out.println("Задача \"" + task + "\" удалена.");
                    } else {
                        System.out.println("Задача не найдена.");
                    }
                    break;
                case 3:
                    System.out.print("Введите новую задачу: ");
                    String newTask = scanner.nextLine();
                    taskList.addLast(newTask);
                    System.out.println("Задача добавлена.");
                    break;
                case 4:
                    System.out.println("Выход.");
                    return;
                default:
                    System.out.println("Неверный ввод.");
            }
        }
    }
}

