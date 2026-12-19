/*Задача 16
Реализовать алгоритмы поиска, вставки, удаления элементов таблицы и распечатки таблицы и метод рехэширования таблицы при увеличении размера данных.
Ключ ФИО
Хэш функция деления
Метод цепочек*/
import java.util.Scanner;

public class ASD_Lab_5 {

    // Узел цепочки
    static class Node {
        String key;      // ФИО
        Node next;       // Ссылка на следующий элемент в цепочке

        Node(String k) {
            key = k;
            next = null;
        }
    }

    // Хэш-таблица
    static class HashTable {
        Node[] table;    // Массив ячеек
        int size;        // Размер таблицы
        int count;       // Количество элементов в таблице

        HashTable(int initialSize) {
            size = initialSize;
            table = new Node[size];
            count = 0;
        }

        // Хэш-функция деления
        int hashFunc(String key) {
            int sum = 0;
            for (int i = 0; i < key.length(); i++) {
                sum = sum + key.charAt(i); // Сумма кодов символов
            }
            return sum % size; // Остаток от деления на размер таблицы
        }

        // Вставка
        void insert(String key) {
            if (count * 100 / size >= 70) {
                rehash();
            }

            int index = hashFunc(key);
            Node current = table[index];

            // Проверяем есть ли уже такой ключ в цепочке
            while (current != null) {
                if (current.key.equals(key)) {
                    return;
                }
                current = current.next;
            }

            // Если нет добавляем новый узел в начало цепочки
            Node newNode = new Node(key);
            newNode.next = table[index];
            table[index] = newNode;
            count++;
        }

        // Поиск
        boolean search(String key) {
            int index = hashFunc(key);
            Node current = table[index];

            while (current != null) {
                if (current.key.equals(key)) {
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        // Удаление
        void remove(String key) {
            int index = hashFunc(key);
            Node current = table[index];
            Node prev = null;

            while (current != null) {
                if (current.key.equals(key)) {
                    if (prev == null) {
                        // Удаляем голову цепочки
                        table[index] = current.next;
                    } else {
                        // Удаляем из середины или конца
                        prev.next = current.next;
                    }
                    count--;
                    return;
                }
                prev = current;
                current = current.next;
            }
        }

        // Рехеширование
        void rehash() {
            int newSize = size * 2;
            Node[] oldTable = table;

            table = new Node[newSize];
            size = newSize;
            count = 0;

            // Переносим все старые элементы в новую таблицу
            for (int i = 0; i < oldTable.length; i++) {
                Node current = oldTable[i];
                while (current != null) {
                    insert(current.key);
                    current = current.next;
                }
            }
            System.out.println("Таблица увеличена, новый размер: " + size);
        }

        // Печать таблицы
        void printTable() {
            System.out.println("\nХэш-таблица (размер " + size + ", элементов " + count + ")");
            for (int i = 0; i < size; i++) {
                System.out.print("Ячейка " + i + ": ");
                Node current = table[i];
                if (current == null) {
                    System.out.println("пусто");
                } else {
                    while (current != null) {
                        System.out.print("[" + current.key + "] ");
                        current = current.next;
                    }
                    System.out.println();
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashTable ht = new HashTable(3);

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить ФИО");
            System.out.println("2. Найти ФИО");
            System.out.println("3. Удалить ФИО");
            System.out.println("4. Показать таблицу");
            System.out.println("5. Выйти");
            System.out.print("Выберите действие: ");

            String line = sc.nextLine();
            int choice = 0;
            boolean isNumber = true;

            // Проверяем каждый символ — цифра ли это
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (c < '0' || c > '9') {
                    isNumber = false;
                    break;
                }
            }

            if (isNumber == true && line.length() > 0) {
                choice = Integer.parseInt(line);
            } else {
                System.out.println("Ошибка: введите число от 1 до 5.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Введите ФИО: ");
                String key = sc.nextLine();
                ht.insert(key);
                System.out.println("Сотрудник добавлен.");
            } else if (choice == 2) {
                System.out.print("Введите ФИО для поиска: ");
                String key = sc.nextLine();
                if (ht.search(key) == true) {
                    System.out.println("Сотрудник найден.");
                } else {
                    System.out.println("Сотрудник не найден.");
                }
            } else if (choice == 3) {
                System.out.print("Введите ФИО для удаления: ");
                String key = sc.nextLine();
                ht.remove(key);
                System.out.println("Сотрудник удален.");
            } else if (choice == 4) {
                ht.printTable();
            } else if (choice == 5) {
                System.out.println("Выход");
                break;
            } else {
                System.out.println("Неверный выбор.");
            }
        }
    }
}
