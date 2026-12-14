import java.util.Scanner;

public class Question17 {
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
        Node slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (fast.next.next == head) fast = fast.next;

        Node head1 = head;
        Node head2 = slow.next;
        slow.next = head1; 
        fast.next = head2; 

        printCircular(head1);
        printCircular(head2);
    }
}
