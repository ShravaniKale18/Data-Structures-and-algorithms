package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


public class OddEvenLinkedList {

    public static Node oddEvenList(Node head) {

        if(head == null) {
            return head;
        }

        Node odd = head;
        Node even = head.next;
        Node evenHead = even;

        while(even != null && even.next != null) {

            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;

        }

        odd.next = evenHead;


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
            temp = temp.next;
        }

        return head;
    }

    static void printLL(Node head) {
        if(head == null) {
            return;
        }

        while(head != null) {
            System.out.print(head.data+"->");
            head = head.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        Node head = createLL(nums);
        printLL(head);

        System.out.println();
        head  = oddEvenList(head);
        printLL(head);

    }
}
