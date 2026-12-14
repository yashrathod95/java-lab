import java.util.Scanner;

public class Question09 {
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
        long t = sc.nextLong();

        Node left = head, right = tail;
        StringBuilder sb = new StringBuilder();
        boolean found = false;

        while (left != null && left != right && right.next != left) {
            long sum = (long) left.data + right.data;
            if (sum == t) {
                sb.append(left.data).append(' ').append(right.data).append('\n');
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < t) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }

        if (found) System.out.print(sb);
        else System.out.println(-1);
    }
}
