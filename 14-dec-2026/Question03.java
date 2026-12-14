import java.util.Scanner;

public class Question03 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head, tail;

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
        int x = sc.nextInt(), p = sc.nextInt();

        Node cur = head;
        for (int i = 0; i < p; i++) cur = cur.next;

        Node node = new Node(x);
        node.prev = cur;
        node.next = cur.next;
        if (cur.next != null) {
            cur.next.prev = node;
        } else {
            tail = node;
        }
        cur.next = node;

        printBoth();
    }
}
