/*Задача 16
Дано N-дерево. Найти все поддеревья, вершины которых имеют номера:
нечётные, если вершина находится на нечётном расстоянии от корня,
и чётные в противном случае.*/

public class ASD_Lab_4 {
    static class Node {
        int value;
        Node[] kids;
        int kidsCount;

        Node(int val, int size) {
            value = val;
            kids = new Node[size];
            kidsCount = 0;
        }
        void addKid(Node child) {
            kids[kidsCount] = child;
            kidsCount++;
        }
    }

    static void printTree(Node uzel, String prefix, boolean isLast, int level) {
        if (uzel == null) return;
        boolean levelChet = (level % 2 == 0);
        boolean valueChet = (uzel.value % 2 == 0);
        if (levelChet != valueChet) {
            return;
        }

        if (isLast == true) {
            System.out.println(prefix + "└── " + uzel.value);
        } else {
            System.out.println(prefix + "├── " + uzel.value);
        }

        for (int i = 0; i < uzel.kidsCount; i++) {
            boolean lastChild = false;
            if (i == uzel.kidsCount - 1) {
                lastChild = true;
            }

            String newPrefix = "";
            if (isLast == true) {
                newPrefix = prefix + "    ";
            } else {
                newPrefix = prefix + "│   ";
            }
            printTree(uzel.kids[i], newPrefix, lastChild, level + 1);
        }
    }

    // Обход
    static void obhod(Node uzel, int level) {
        if (uzel == null) return;

        boolean levelChet = (level % 2 == 0);
        boolean valueChet = (uzel.value % 2 == 0);

        if (levelChet == valueChet) {
            System.out.println("\nПодходящее поддерево с корнем " + uzel.value);
            System.out.println(uzel.value);

            for (int i = 0; i < uzel.kidsCount; i++) {
                boolean lastChild = (i == uzel.kidsCount - 1);
                printTree(uzel.kids[i], "", lastChild, level + 1);
            }
        }

        for (int i = 0; i < uzel.kidsCount; i++) {
            obhod(uzel.kids[i], level + 1);
        }
    }

    public static void main(String[] args) {
        // N-дерево:
        //          1
        //       /  |   \
        //      2   3    4
        //    / |\  |   / | \
        //   5  6 7 8  9 10 11
        //   |      |    /\
        //  12     14   13 15

        Node n1 = new Node(1, 3);
        Node n2 = new Node(2, 3);
        Node n3 = new Node(3, 1);
        Node n4 = new Node(4, 3);

        Node n5 = new Node(5, 1);
        Node n6 = new Node(6, 0);
        Node n7 = new Node(7, 0);

        Node n8 = new Node(8, 1);

        Node n9 = new Node(9, 0);
        Node n10 = new Node(10, 2);
        Node n11 = new Node(11, 0);

        Node n12 = new Node(12, 0);
        Node n14 = new Node(14, 0);
        Node n13 = new Node(13, 0);
        Node n15 = new Node(15, 0);

        n1.addKid(n2);
        n1.addKid(n3);
        n1.addKid(n4);

        n2.addKid(n5);
        n2.addKid(n6);
        n2.addKid(n7);

        n3.addKid(n8);

        n4.addKid(n9);
        n4.addKid(n10);
        n4.addKid(n11);

        n5.addKid(n12);
        n8.addKid(n14);
        n10.addKid(n13);
        n10.addKid(n15);

        obhod(n1, 0);
    }
}
