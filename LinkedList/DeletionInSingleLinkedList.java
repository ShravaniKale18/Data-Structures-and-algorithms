package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


public class DeletionInSingleLinkedList {

    public static Node deleteAtHead(Node head) {

        if (head == null) {
            return null;
        }

        head = head.next;

        return head;
    }

    public static Node deleteAtTail(Node head) {

        if (head == null || head.next == null) {
            return null;
        }

        Node temp = head;

        while(temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;

        return head;
    }

    public static Node deleteAtAnyPos(Node head, int pos){

        Node temp = head;
        int cnt = 1;

        if (pos == 1) {
            return deleteAtHead(head);
        }

        if (pos < 0) {
            return null;
        }   

        while(cnt < pos - 1 && temp != null) {
            cnt++;
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            return null;
        }

        Node prev = temp.next;
        temp.next = prev.next;

        return head;
    }

    public static Node createLL(int[] nums) {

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

        head = deleteAtHead(head);
        head = deleteAtTail(head);
        head = deleteAtAnyPos(head, 2);
    }
}
