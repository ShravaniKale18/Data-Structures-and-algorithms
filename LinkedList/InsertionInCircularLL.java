package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class InsertionInCircularLL {

    static Node insertAtHead(Node head, int data) {

        Node newNode = new Node(data);

        if(head == null) {
            newNode.next = newNode;
            return newNode;
        }

        Node temp = head;

        while(temp.next != head) {
            temp = temp.next;
        }

        newNode.next = head;
        temp.next = newNode;

        return newNode;
    }

    static Node insertAtTail(Node head, int data) {

        Node newNode = new Node(data);

        if(head == null) {
            newNode.next = newNode;
            return newNode;
        }

        Node temp = head;

        while(temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;

        return head;
    }

    static Node insertAtPos(Node head, int data, int pos) {

        Node newNode = new Node(data);

        if(pos < 0) {
            return null;
        }

        if (pos == 1) {
            return insertAtHead(head, data);
        }

        if(head == null) {
            newNode.next = newNode;
            return newNode;
        }

        Node temp = head;
        int cnt = 1;

        while(cnt < pos - 1 && temp != null) {
            cnt++;
            temp = temp.next;
        }

        Node front = temp.next;
        temp.next = newNode;
        newNode.next = front;

        return head;
    }

    static Node createLL(int[] nums) {
        if (nums.length == 0) {
            return null;
        }

        Node head = new Node(nums[0]);
        Node temp = head;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i]);
            temp.next = newNode;
            temp = newNode;
        }

        temp.next = head;

        return head;
    }

    static void printLL(Node head) {
        if (head == null) {
            return;
        }

        Node temp = head;

        do{
            System.out.print(temp.data+"->");
            temp = temp.next;
        }while(temp != head);

    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};

        Node head = createLL(nums);
        head = insertAtHead(head, 5);
        head = insertAtTail(head, 60);
        head = insertAtPos(head, 15, 2);

        printLL(head);
    }
}
