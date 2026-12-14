import java.util.Scanner;

public class Question20 {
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
        int k = sc.nextInt();

        Node head = new Node(1);
        Node tail = head;
        for (int i = 2; i <= n; i++) {
            tail.next = new Node(i);
            tail = tail.next;
        }
        tail.next = head;

        Node prev = tail, cur = head;
        int size = n;
        while (size > 1) {
            int steps = (k - 1) % size;
            for (int i = 0; i < steps; i++) {
                prev = cur;
                cur = cur.next;
            }
            prev.next = cur.next; 
            cur = cur.next;      
            size--;
        }

        System.out.println(cur.data);
    }
}
