import java.util.Scanner;

public class Question18 {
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
        if (head != null) {
            Node prev = tail, cur = head, nxt;
            do {
                nxt = cur.next;
                cur.next = prev;
                prev = cur;
                cur = nxt;
            } while (cur != head);
            head = prev; // old last node is the new head
        }

        printCircular(head);
    }
}
