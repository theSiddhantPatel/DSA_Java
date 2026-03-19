public class circularQimplementUsingArray {
    public static class circularQ {
        int front = -1;
        int rear = -1;
        int size = 0;
        int[] arr = new int[5];

        public void add(int val) throws Exception {
            if (size == arr.length) {
                // System.out.println("Queue is full");
                throw new Exception("Queue is full");
                // return;
            } else if (size == 0) {
                front = rear = 0;
                arr[0] = val;
            }
            // if (rear == front - 1) {
            else if (rear < arr.length - 1) {
                arr[++rear] = val;
            } else if (rear == arr.length - 1) {
                rear = 0;
                arr[0] = val;
            }
            size++;
        }

        public int remove() throws Exception {
            if (size == 0) {
                // System.out.println("Queue is empty");
                throw new Exception("Queue is Empty");
                // return -1;
            } else if (front == arr.length - 1) {
                int val = arr[front];
                front = 0;
                return val;
            } else {
                int val = arr[front];
                front++;
                size--;
                return val;
            }

        }

        public int peek() throws Exception {
            if (size == 0) {
                // System.out.println("Queue is empty");
                // return -1;
                throw new Exception("Queue is empty");
            }
            return arr[front];
        }

        public boolean isEmpty() {
            // if (size == 0)
            // return true;
            // return false;
            return size == 0;
        }

        public void display() throws Exception {
            if (size == 0) {
                // System.out.println("Queue is empty");
                throw new Exception("Queue is empty");
            } else if (front <= rear) {
                for (int i = front; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
            } else { // for this condition if(r<f)
                for (int i = front; i < arr.length - 1; i++) {
                    System.out.print(arr[i] + " ");
                }
                for (int i = 0; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
            }

        }

    }

    public static void main(String[] args) throws Exception {
        circularQ cq = new circularQ();
        cq.peek();
        cq.display();
        cq.add(5);
        cq.add(6);
        cq.display();
        cq.peek();
        cq.remove();
        cq.add(3);
        cq.display();
    }

}
