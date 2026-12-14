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
        // slow and fast pointers: slow ends at the last node of the first half
        Node slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (fast.next.next == head) fast = fast.next; // even N: move fast onto the last node

        Node head1 = head;
        Node head2 = slow.next;
        slow.next = head1; // first half becomes circular
        fast.next = head2; // second half becomes circular

        printCircular(head1);
        printCircular(head2);
    }
}
