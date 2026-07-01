import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {

       TaskManager manager = new TaskManager();
       manager.loadFromFile();
       Scanner scanner = new Scanner(System.in);
       boolean running = true;

       System.out.println("=== Трекер задач ===");

       while (running) {
        System.out.println("\n1. Добавить задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Отметить выполненной");
        System.out.println("4. Удалить задачу");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");

        String input = scanner.nextLine();

        switch (input) {
         case "1":
          System.out.print("Введите название задачи: ");
          String title = scanner.nextLine();
          manager.addTask(title);
          break;
         case "2":
          manager.showAll();
          break;
         case "3":
          System.out.print("Введите ID задачи: ");
          int doneId = Integer.parseInt(scanner.nextLine());
          manager.markDone(doneId);
          break;
         case "4":
          System.out.print("Введите ID задачи: ");
          int deleteId = Integer.parseInt(scanner.nextLine());
          manager.deleteTask(deleteId);
          break;
         case "0":
          manager.saveToFile();
          running = false;
          System.out.println("До свидания!");
          break;
         default:
          System.out.println("Неизвестная команда, попробуй ещё раз.");
        }
       }
       scanner.close();
      }
     }

