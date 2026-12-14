import java.util.Scanner;

public class Question14 {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head, tail;

    // insert at the end and keep the list circular (last.next = head)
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

    // stop when we come back to the starting node
    static void printCircular(Node start) {
        if (start == null) {
            System.out.println("Empty");
            return;
        }
        Node cur = start;
        do {
            System.out.print(cur.data);
            cur = cur.next;
            if (cur != start) System.out.print(" ");
        } while (cur != start);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) append(sc.nextInt());
        int x = sc.nextInt(), y = sc.nextInt();

        // insert X at the beginning
        Node first = new Node(x);
        if (head == null) {
            head = tail = first;
            first.next = first;
        } else {
            first.next = head;
            tail.next = first; // last node must point to the new head
            head = first;
        }

        // insert Y at the end
        Node last = new Node(y);
        last.next = head;
        tail.next = last;
        tail = last;

        printCircular(head);
    }
}
