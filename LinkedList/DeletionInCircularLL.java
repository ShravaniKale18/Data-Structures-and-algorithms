package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class DeletionInCircularLL {

    static Node deleteAtHead(Node head) {
        if(head == null) {
            return null;
        }

        if(head.next == head) {
            return null;
        }

        Node temp = head;

        while(temp.next != head) {
            temp = temp.next;
        }

        head = head.next;
        temp.next = head;

        return head;
    }

    static Node deleteAtTail(Node head) {

        if(head == null) {
            return null;
        }

        if(head.next == head) {
            return null;
        }

        Node temp = head;

        while(temp.next.next != head) {
            temp = temp.next;
        }

        temp.next = head;

        return head;
    }

    static Node deleteAtPos(Node head, int pos) {
        if(pos <= 0) {
            return head;
        }

        if(pos == 1) {
            return deleteAtHead(head);
        }

        if (head == null) {
            return null;
        }

        if(head.next == head) {
            return null;
        }

        Node temp = head;
        int cnt = 1;

        while (cnt < pos - 1 && temp.next == head) {
            temp = temp.next;
            cnt++;
        }

        Node delNode = temp.next;
        Node front = delNode.next;
        temp.next = front;

        return head;
    }

    static Node createLL(int[] nums) {
        if(nums.length == 0) {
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
        if(head == null) {
            return;
        }

        Node temp = head;

        do{
            System.out.print(temp.data+"->"); 
            temp = temp.next;
        }while(temp != head);

    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6};

        Node head = createLL(nums);
        printLL(head);

        System.out.println();
        head = deleteAtHead(head);
        head = deleteAtTail(head);
        head = deleteAtPos(head, 2);
        printLL(head);
    }
}
