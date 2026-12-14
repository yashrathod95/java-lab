import java.util.Scanner;

public class Question19 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head;

    // build circular doubly list: last.next = head and head.prev = last
    static void append(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            node.next = node;
            node.prev = node;
        } else {
            Node last = head.prev;
            node.next = head;
            node.prev = last;
            last.next = node;
            head.prev = node;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) append(sc.nextInt());
        int x = sc.nextInt();

        // insert at the beginning - last node reached directly through head.prev
        Node node = new Node(x);
        if (head == null) {
            node.next = node;
            node.prev = node;
        } else {
            Node last = head.prev;
            node.next = head;   // 1
            node.prev = last;   // 2
            last.next = node;   // 3
            head.prev = node;   // 4
        }
        head = node;

        // head -> tail using next
        Node cur = head;
        do {
            System.out.print(cur.data);
            cur = cur.next;
            if (cur != head) System.out.print(" ");
        } while (cur != head);
        System.out.println();

        // tail -> head using prev, starting from head.prev
        Node start = head.prev;
        cur = start;
        do {
            System.out.print(cur.data);
            cur = cur.prev;
            if (cur != start) System.out.print(" ");
        } while (cur != start);
        System.out.println();
    }
}
