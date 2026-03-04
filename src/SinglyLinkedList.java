// SinglyLinkedList.java
import java.util.NoSuchElementException;

public class SinglyLinkedList<T> {
    private Node<T> head;
    private int size;

    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    // Добавление в конец
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Добавление в начало
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // Удаление первого элемента
    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("Список пуст");
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }

    // Удаление элемента по индексу (0-based)
    public T remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) return removeFirst();
        Node<T> prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }
        T data = prev.next.data;
        prev.next = prev.next.next;
        size--;
        return data;
    }

    // Получение элемента по индексу
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    // Размер списка
    public int size() {
        return size;
    }

    // Проверка на пустоту
    public boolean isEmpty() {
        return size == 0;
    }

    // Удаление всех элементов, удовлетворяющих условию
    public int removeIf(java.util.function.Predicate<T> condition) {
        int removedCount = 0;
        while (head != null && condition.test(head.data)) {
            head = head.next;
            size--;
            removedCount++;
        }
        if (head == null) return removedCount;
        Node<T> prev = head;
        Node<T> current = head.next;
        while (current != null) {
            if (condition.test(current.data)) {
                prev.next = current.next;
                size--;
                removedCount++;
                current = prev.next;
            } else {
                prev = current;
                current = current.next;
            }
        }
        return removedCount;
    }

    // Вывод списка в строку
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}