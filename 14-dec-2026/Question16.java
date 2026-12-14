import java.util.Scanner;

public class Question16 {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head, tail;

    static void append(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
            node.next = node;
        } else {
            tail.next = node;
            node.next = head;
            tail = node;
        }
    }

    static void printCircular(Node start) {
        if (start == null) {
            System.out.println("Empty");
            return;
        }
        StringBuilder sb = new StringBuilder();
        Node cur = start;
        do {
            if (sb.length() > 0) sb.append(' ');
            sb.append(cur.data);
            cur = cur.next;
        } while (cur != start);
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) append(sc.nextInt());
        int x = sc.nextInt();

        Node node = new Node(x);
        if (head == null) {
            head = tail = node;
            node.next = node;
        } else if (x < head.data) {
            node.next = head;
            tail.next = node;
            head = node;
        } else {
            Node cur = head;
            while (cur.next != head && cur.next.data <= x) cur = cur.next;
            node.next = cur.next;
            cur.next = node;
            if (cur == tail) tail = node;
        }

        printCircular(head);
    }
}
