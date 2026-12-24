package LinkedList;

//Insertion operation in singly linked list 

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class InsertionInSingleLinkedList {

    public static Node insertAtHead(Node head, int data) {

        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;

        return head;
    }

    public static Node insertAtTail(Node head, int data) {

        if (head == null) {
            return new Node(data);
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        Node newNode = new Node(data);
        temp.next = newNode;

        return head;
    }

   public static Node insertAtAnyPos(Node head, int data, int pos) {

        if (pos < 0) {
            return head;
        }

        if (pos == 0) {
            return insertAtHead(head, data);
        }

        Node temp = head;
        int cnt = 0;

        while (temp != null && cnt < pos - 1) {
            temp = temp.next;
            cnt++;
        }

        if (temp == null) {
            return head;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    public static Node createLL(int[] nums) {

        if (nums.length == 0) {
            return null;
        }

        Node head = new Node(nums[0]);
        Node temp = head;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i]);
            temp.next = newNode;
            temp = temp.next;
        }

        return head;
    }

    public static void printLL(Node head) {

        while(head != null) {
            System.out.print(head.data + "->");
            head = head.next;
        }

        System.out.println("null");
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        Node head = createLL(nums);

        head = insertAtHead(head, 100);
        head = insertAtTail(head, 100);
        head = insertAtAnyPos(head, 100, 2);

    }
}
