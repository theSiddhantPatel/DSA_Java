
public class arrImplementation {

    static class Queue {

        int front = -1;
        int rear = -1;
        int size = 0;
        int[] arr = new int[5];

        public void add(int val) {
            if (rear == arr.length - 1) {
                // if(size==arr.length)
                System.out.println("Queue is full");
                return;
            }
            if (front == -1) {
                front = rear = 0;
                arr[0] = val;
            } else
                arr[++rear] = val;
            size++;
        }

        public int reomove() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }
            front++;
            size--;
            return arr[front - 1];
        }

        public int peek() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }

        public boolean isEmpty() {
            if (size == 0)
                return true;
            return false;
            // return size == 0;
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue is empty");
            } else {
                for (int i = front; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
            }

        }

    }

    public static void main(String[] args) {
        Queue a = new Queue();
        a.add(5);
        a.add(4);
        a.display();
        a.reomove();
        System.out.println();
        a.display();
        System.out.println();
        a.display();
        a.add(1);
        a.add(2);
        a.add(3);
        a.display();
        a.add(0);// queue is full
        System.out.println(a.peek());
        System.out.println("isEmpty:" + a.isEmpty());

    }

}
