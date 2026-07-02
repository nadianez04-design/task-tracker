import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {

       ContactManager manager = new ContactManager();
       manager.loadFromFile();
       Scanner scanner = new Scanner(System.in);
       boolean running = true;

       System.out.println("=== Контакты ===");

       while (running) {
        System.out.println("\n1. Добавить контакт");
        System.out.println("2. Показать все контакты");
        System.out.println("3. Найти по имени");
        System.out.println("4. Редактировать контакт");
        System.out.println("5. Удалить контакт");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");

        String input = scanner.nextLine();

        switch (input) {
         case "1":
          System.out.print("Введите название контакта: ");
          String name = scanner.nextLine();
          System.out.println("Введите номер телефона: ");
          String phone = scanner.nextLine();
          manager.addContact(name, phone);
          break;
         case "2":
          manager.showAll();
          break;
         case "3":
          System.out.print("Введите имя контакта: ");
          String contact = scanner.nextLine();
          manager.findByName(contact);
          break;
         case "4":
          System.out.print("Введитe id контакта: ");
          int editId = Integer.parseInt(scanner.nextLine());
          System.out.println("Ведите новое имя: ");
          String newName = scanner.nextLine();
          System.out.println("Введите новый телефон: ");
          String newPhone = scanner.nextLine();
          manager.editContact(editId, newName, newPhone);
          break;
         case "5":
          System.out.println("Введите ID контакта: ");
          int id = Integer.parseInt(scanner.nextLine());
          manager.deleteContact(id);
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

