import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    private static final String FILE_NAME = "tasks.txt";

    public void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (Task task : tasks) {
                writer.write(task.getId() + "," + task.getTitle() + "," + task.isDone() + "\n");
            }
            System.out.println("Задачи сохранены.");
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // файла ещё нет — это нормально при первом запуске

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                boolean isDone = Boolean.parseBoolean(parts[2]);

                Task task = new Task(id, title);
                task.setDone(isDone);
                tasks.add(task);

                if (id >= nextId) nextId = id + 1;
            }
            System.out.println("Задачи загружены.");
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
    }


    public void addTask(String title) {
        Task task = new Task(nextId, title);
        tasks.add(task);
        nextId++;
        System.out.println("Задача добавлена: " + task);
    }
    public void showAll() {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }
        System.out.println("--- Все задачи ---");
        for (Task task : tasks){
            System.out.println(task);
        }
    }

    public void markDone(int id) {
        for (Task task : tasks){
            if (task.getId() == id) {
                task.setDone(true);
                System.out.println("Задача выполнена: " + task);
                return;
            }
        }
        System.out.println("Задача с ID " + id + " не найдена.");
    }
    public void deleteTask(int id) {
        Task toDelete = null;
        for (Task task : tasks){
            if (task.getId() == id ) {
                toDelete = task;
                break;
            }
        }
        if (toDelete != null){
            tasks.remove(toDelete);
            System.out.println("Задача удалена.");
        }else{
            System.out.println("Задача с ID " + id + " не найдена.");
        }
    }
}
