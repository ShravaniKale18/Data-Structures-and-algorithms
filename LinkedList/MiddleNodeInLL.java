package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class MiddleNodeInLL {

    public static Node middleNode(Node head) {

        if(head == null) {
            return head;
        }

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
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
        head = middleNode(head);
        printLL(head);

    }
}
