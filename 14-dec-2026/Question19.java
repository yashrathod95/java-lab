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

        Node node = new Node(x);
        if (head == null) {
            node.next = node;
            node.prev = node;
        } else {
            Node last = head.prev;
            node.next = head;   
            node.prev = last;   
            last.next = node;   
            head.prev = node;   
        }
        head = node;

        StringBuilder fwd = new StringBuilder();
        Node cur = head;
        do {
            if (fwd.length() > 0) fwd.append(' ');
            fwd.append(cur.data);
            cur = cur.next;
        } while (cur != head);

        StringBuilder bwd = new StringBuilder();
        Node start = head.prev;
        cur = start;
        do {
            if (bwd.length() > 0) bwd.append(' ');
            bwd.append(cur.data);
            cur = cur.prev;
        } while (cur != start);

        System.out.println(fwd);
        System.out.println(bwd);
    }
}
