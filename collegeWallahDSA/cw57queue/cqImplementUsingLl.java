public class cqImplementUsingLl {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static class circularQ {
        Node head = null;
        Node tail = null;
        int size = 0;

        public void add(int data) {
            Node temp = new Node(data);
            if (size == 0) {
                head = temp;
                tail = temp;
                tail.next = head;
            } else {
                tail.next = temp;
                tail = temp;
                tail.next = head;
            }
            size++;
        }

        public int remove() throws Exception {
            if (size == 0) {
                // System.out.println("Queue is empty");
                // return -1;
                throw new Exception("Queue is Empty");
            }
            int frontData = head.data;
            if (size == 1) {
                head = null;
                tail = null;

            } else {
                head = head.next;
                tail.next = head;
            }
            size--;
            return frontData;
        }

        public int peek() throws Exception {
            if (size == 0) {
                // System.out.println("Queue is empty");
                // return -1;
                throw new Exception("Queue is empty");
            }
            return head.data;

        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void display() throws Exception {
            if (size == 0) {
                // System.out.println("Queue is empty ");
                throw new Exception("Queue is empty");
            }
            Node curr = head;
            do {
                System.out.print(curr.data + " ");
                curr = curr.next;
            } while (curr != head);
            System.out.println();

        }

    }

    public static void main(String[] args) throws Exception {
        circularQ cq = new circularQ();
        cq.add(10);
        cq.add(20);
        cq.add(30);
        cq.display();
        System.out.println(cq.remove());
        System.out.println();
        cq.display();
        System.out.println();
        System.out.println(cq.peek());
        System.out.println(cq.isEmpty());

    }
}
