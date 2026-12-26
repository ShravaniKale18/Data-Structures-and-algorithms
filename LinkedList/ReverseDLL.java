package LinkedList;

class Node{
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class ReverseDLL {

    static Node reverseDLL(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node temp = head;
        Node newHead = null;

        while (temp != null) {

            Node front = temp.next;
            temp.next = temp.prev;
            temp.prev = front;

            newHead = temp;

            temp = front;
        }

        return newHead;
    }

    static Node createLL(int[] nums) {

        if (nums.length == 0) {
            return null;
        }


        Node curr = new Node(nums[0]);
        Node temp = curr;
        temp.prev = null;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i]);
            temp.next = newNode;
            newNode.prev = temp;
            temp = temp.next;
        }

        return curr;
    }

    static void printLL(Node head) {
        if (head == null) {
            return;
        }

        while(head != null)  {
            System.out.print(head.data+"<->");
            head = head.next;
        }

        System.out.print("null");
    }
    
    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6};
        Node head = createLL(nums);
        head = reverseDLL(head);

        printLL(head);
    }
    
}
