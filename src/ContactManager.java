import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ContactManager {
    private Map<Integer, Contact> contacts = new HashMap<>();
    private int nextId = 1;
    private static final String FILE_NAME = "contacts.txt";

    public void addContact(String name, String phone) {
        Contact contact = new Contact(nextId, name, phone);
        contacts.put(nextId, contact);
        nextId++;
        System.out.println("Контакт добавлен: " + contact);
    }

    public void showAll() {
        if (contacts.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        System.out.println("--- Все контакты ---");
        for (Contact contact : contacts.values()) {
            System.out.println(contact);
        }
    }

    public void findByName(String name) {
        for (Contact contact : contacts.values()) {
            if (contact.getName().equals(name)) {
                System.out.println(contact);
                return;
            }
        }
        System.out.println("Контакт не найден");
    }

    public void deleteContact(int id) {
        if (contacts.containsKey(id)) {
            contacts.remove(id);
            System.out.println("Контакт удален");
        } else {
            System.out.println("Контакт не найден");
        }
    }

    public void editContact(int id, String newName, String newPhone) {
        if (contacts.containsKey(id)) {
            Contact contact = contacts.get(id);
            contact.setName(newName);
            contact.setPhone(newPhone);
            System.out.println("Контакт обновлен " + contact);
        } else {
            System.out.println("Контакт не найден");
        }
    }

    public void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (Contact contact : contacts.values()) {
                writer.write(contact.getId() + ", " + contact.getName() + ", " + contact.getPhone() + "\n");
            }
            System.out.println("Контакты сохранены.");
        } catch (IOException e) {
            System.out.println("Ошибка сохранения контакта!" + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String phone = parts[2];

                Contact contact = new Contact(id, name, phone);
                contacts.put(id, contact);
                if (id >= nextId) {
                    nextId = id + 1;
                }
            }
                System.out.println("Контакты загружены.");

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
    }
}