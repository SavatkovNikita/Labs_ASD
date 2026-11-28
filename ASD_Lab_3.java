/*Задача 16
Дано бинарное дерево. Найти все поддеревья, листья которых
находятся в заданном диапазоне высот от корня поддерева.*/
import java.util.Scanner;

public class ASD_Lab_3 {

    static class Node {
        int val;
        Node left;
        Node right;

        Node(int num) {
            val = num;
        }
    }

    static void printTree(Node uzel, String prefix, boolean isLeft) {
        if (uzel != null) {
            System.out.println(prefix + (isLeft ? "├── " : "└── ") + uzel.val);
            printTree(uzel.left, prefix + (isLeft ? "│   " : "    "), true);
            printTree(uzel.right, prefix + (isLeft ? "│   " : "    "), false);
        }
    }

    static int[] check(Node uzel, int minH, int maxH) {
        if (uzel == null) {
            return null;
        }

        int curMin, curMax;

        if (uzel.left == null && uzel.right == null) {
            curMin = 0;
            curMax = 0;
        } else {
            int[] leftRes = check(uzel.left, minH, maxH);
            int[] rightRes = check(uzel.right, minH, maxH);

            if (leftRes[0] < rightRes[0]) {
                curMin = leftRes[0] + 1;
            } else {
                curMin = rightRes[0] + 1;
            }

            if (leftRes[1] > rightRes[1]) {
                curMax = leftRes[1] + 1;
            } else {
                curMax = rightRes[1] + 1;
            }
        }

        if (curMin >= minH && curMax <= maxH) {
            System.out.println("\nПодходящее поддерево с корнем " + uzel.val + ":");
            System.out.println(uzel.val);
            printTree(uzel.left, "", true);
            printTree(uzel.right, "", false);
        }
        return new int[]{curMin, curMax};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // бинарное дерево:
        //              1
        //           /     \
        //         2         3
        //       /   \      /   \
        //      4     5     6     7
        //     / \   / \   / \   / \
        //    8   9 10 11 12 13 14 15

        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n6 = new Node(6);
        Node n7 = new Node(7);
        Node n8 = new Node(8);
        Node n9 = new Node(9);
        Node n10 = new Node(10);
        Node n11 = new Node(11);
        Node n12 = new Node(12);
        Node n13 = new Node(13);
        Node n14 = new Node(14);
        Node n15 = new Node(15);

        n1.left = n2;
        n1.right = n3;

        n2.left = n4;
        n2.right = n5;
        n3.left = n6;
        n3.right = n7;

        n4.left = n8;
        n4.right = n9;
        n5.left = n10;
        n5.right = n11;
        n6.left = n12;
        n6.right = n13;
        n7.left = n14;
        n7.right = n15;

        System.out.print("Введите минимальную высоту: ");
        int userMin = sc.nextInt();
        System.out.print("Введите максимальную высоту: ");
        int userMax = sc.nextInt();
        int minH = 3 - userMax;
        int maxH = 3 - userMin;
        check(n1, minH, maxH);
        System.out.println();
    }
}
