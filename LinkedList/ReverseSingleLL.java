package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ReverseSingleLL {

    static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        Node ans = solve(prev, curr);

        return ans;
    }

    static Node solve(Node prev, Node curr) {

        if(curr == null) {
            return prev;
        }

        Node front = curr.next;
        curr.next = prev;
        prev = curr;
        curr = front;

        return solve(prev, curr);
    }

    static Node reverse1(Node head) {
        if (head == null) {
            return head;
        }

        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }

        return prev;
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
        head  = reverse(head);
        printLL(head);

    }
}
