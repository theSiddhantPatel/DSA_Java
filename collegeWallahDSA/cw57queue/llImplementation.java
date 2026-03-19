
public class llImplementation {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static class queue {
        Node head = null;
        Node tail = null;
        int size = 0;

        public void add(int data) {
            Node temp = new Node(data);
            if (size == 0) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;

            }
            size++;
        }

        public int remove() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }
            int frontData = head.data;
            head = head.next;
            size--;
            return frontData;
        }

        public int peek() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }
            return head.data;

        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue is empty  ");
            } else {
                Node curr = head;
                while (curr != null) {
                    System.out.print(curr.data + " ");
                    curr = curr.next;
                }
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        queue a = new queue();
        a.add(5);
        a.display();
        a.add(4);
        System.out.println(a.peek());
        a.display();
        a.remove();
        a.display();
        System.out.println(a.peek());
        System.out.println(a.isEmpty());
    }
}
