import java.util.Scanner;

public class Question13 {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            Node node = new Node(sc.nextInt());
            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }
        int c = sc.nextInt();
        if (c == 1 && tail != null) tail.next = head;

        // check without using c: start from the 2nd node
        boolean circular = false;
        if (head != null) {
            Node cur = head.next;
            while (cur != null && cur != head) cur = cur.next;
            circular = (cur == head);
        }

        System.out.println(circular ? "Yes" : "No");
    }
}
