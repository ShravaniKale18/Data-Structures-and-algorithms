package LinkedList;

class Node{
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class CircularDLL {

    public static Node createLL(int[] nums) {

        if (nums.length == 0) {
            return null;
        }

        Node head = new Node(nums[0]);
        Node temp = head;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i]);
            temp.next = newNode;
            newNode.prev = temp;
            temp = newNode;
        }

        temp.next = head;
        head.prev = temp;

        return head;
    }

    static void printLL(Node head) {

        if(head == null) {
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data+"<->");
            temp = temp.next;
        }while(temp != head);

        System.out.println("(back to head)");
    }

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};
        Node head = createLL(nums);
        printLL(head);
    }
}
