public class stackArray {
    public class stackimpArray {

        int top = -1;
        int[] st = new int[10];

        public void push(int x) {
            top = top + 1;
            st[top] = x;
        }

        public int peek() {
            return st[top];
        }

        public int pop() {
            int x = st[top];
            top = top - 1;
            return x;
        }

        public int size() {
            return top + 1;
        }
    }

    public static void main(String[] args) {
        stackArray outer = new stackArray();
        stackimpArray ts = outer.new stackimpArray();

        ts.push(6);
        System.out.println("Top element is: " + ts.peek());
        System.out.println("Stack size is: " + ts.size());
    }
}

