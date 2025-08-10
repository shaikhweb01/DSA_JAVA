

public class impLink {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class LinkList {
        Node head = null;
        Node tail = null;
        int size = 0;

        // Method to add a node at the end
        public void addLast(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
            size++;
        }

        // Method to add a node at the beginning
        public void addFirst(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        // Method to add a node at a specific index
        public void add(int idx, int val) {
            if (idx < 0 || idx > size) {
                System.out.println("Invalid index");
                return;
            }
            if (idx == 0) {
                addFirst(val);
                return;
            }
            if (idx == size) {
                addLast(val);
                return;
            }

            Node temp = head;
            for (int i = 0; i < idx - 1; i++) {
                temp = temp.next;
            }

            Node newNode = new Node(val);
            newNode.next = temp.next;
            temp.next = newNode;
            size++;
        }

        public void delete(int idx){

            if (head == null || idx < 0 || idx >= size) {
                System.out.println("Invalid index");
                return;
            }
            if(idx==0){
                head=head.next;
                
            }
            Node temp=head;
            for(int i=0;i<idx-1;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            if (temp.next == null) {
                tail = temp;
            }

        }

        // Method to print the list
        public void print() {
           
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();

        ll.addFirst(10);
        ll.addFirst(10);
        ll.addFirst(10);
        ll.addFirst(10);
        ll.addFirst(10);
        ll.addLast(20);
        ll.add(1, 15); // Adding 15 at index 1

        System.out.println("Linked List contents:");
        ll.print();  // Expected output: 10 15 20
        ll.delete(3);
        System.out.println("Linked List contents:");
        ll.print();  // Expected output: 10 15 20

    }

    
}
