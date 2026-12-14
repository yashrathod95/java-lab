import java.util.Scanner;

public class Question06 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head, tail;

    // insert at the end, linking both prev and next
    static void append(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
        } else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
    }

    // line 1: head -> tail using next, line 2: tail -> head using prev
    static void printBoth() {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        Node last = null;
        for (Node cur = head; cur != null; cur = cur.next) {
            System.out.print(cur.data);
            if (cur.next != null) System.out.print(" ");
            last = cur;
        }
        System.out.println();

        for (Node cur = last; cur != null; cur = cur.prev) {
            System.out.print(cur.data);
            if (cur.prev != null) System.out.print(" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) append(sc.nextInt());
        int x = sc.nextInt();

        Node cur = head;
        while (cur != null) {
            Node nxt = cur.next;
            if (cur.data == x) {
                if (cur.prev != null) {
                    cur.prev.next = cur.next;
                } else {
                    head = cur.next;
                }
                if (cur.next != null) {
                    cur.next.prev = cur.prev;
                }
            }
            cur = nxt;
        }

        printBoth();
    }
}
