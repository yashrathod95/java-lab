import java.util.Scanner;

public class Question02 {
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
        StringBuilder fwd = new StringBuilder();
        Node last = null;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (fwd.length() > 0) fwd.append(' ');
            fwd.append(cur.data);
            last = cur;
        }
        StringBuilder bwd = new StringBuilder();
        for (Node cur = last; cur != null; cur = cur.prev) {
            if (bwd.length() > 0) bwd.append(' ');
            bwd.append(cur.data);
        }
        System.out.println(fwd);
        System.out.println(bwd);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) append(sc.nextInt());
        int x = sc.nextInt(), y = sc.nextInt();

        // new head
        Node first = new Node(x);
        if (head == null) {
            head = tail = first;
        } else {
            first.next = head;
            head.prev = first;
            head = first;
        }

        // new tail
        Node last = new Node(y);
        last.prev = tail;
        tail.next = last;
        tail = last;

        printBoth();
    }
}
