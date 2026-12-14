import java.util.Scanner;

public class Question11 {
    static class Node {
        String url;
        Node prev, next;

        Node(String url) {
            this.url = url;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node current = new Node(sc.next()); // homepage
        int q = sc.nextInt();

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < q; i++) {
            String op = sc.next();
            if (op.equals("visit")) {
                Node node = new Node(sc.next());
                current.next = node; // drops all forward history
                node.prev = current;
                current = node;
            } else if (op.equals("back")) {
                int steps = sc.nextInt();
                while (steps > 0 && current.prev != null) {
                    current = current.prev;
                    steps--;
                }
                out.append(current.url).append('\n');
            } else { // forward
                int steps = sc.nextInt();
                while (steps > 0 && current.next != null) {
                    current = current.next;
                    steps--;
                }
                out.append(current.url).append('\n');
            }
        }
        System.out.print(out);
    }
}
