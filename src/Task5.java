import java.util.HashMap;
import java.util.Map;

public class Task5 {
    public static void main(String[] args) {
        SinglyLinkedList<String> playlist = new SinglyLinkedList<>();

        // Добавляем 10 песен (с повторами)
        String[] songs = {
                "Bohemian Rhapsody",
                "Imagine",
                "Bohemian Rhapsody",  // повтор
                "Hotel California",
                "Stairway to Heaven",
                "Imagine",             // повтор
                "Smells Like Teen Spirit",
                "Like a Rolling Stone",
                "Bohemian Rhapsody",   // повтор
                "Hey Jude"
        };

        for (String song : songs) {
            playlist.addLast(song);
        }

        // Вывод исходного плейлиста с нумерацией
        System.out.println("Исходный плейлист:");
        printNumberedList(playlist);

        // Подсчёт частоты каждого трека
        Map<String, Integer> frequency = new HashMap<>();
        for (int i = 0; i < playlist.size(); i++) {
            String song = playlist.get(i);
            frequency.put(song, frequency.getOrDefault(song, 0) + 1);
        }

        // Удаляем все треки, которые встречаются более одного раза
        // (проходим с конца, чтобы не сбивать индексы)
        for (int i = playlist.size() - 1; i >= 0; i--) {
            String song = playlist.get(i);
            if (frequency.get(song) > 1) {
                playlist.remove(i);
            }
        }

        System.out.println("\nПлейлист после удаления повторных треков:");
        printNumberedList(playlist);
    }

    private static void printNumberedList(SinglyLinkedList<String> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }
}
