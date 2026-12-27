package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SearchInCircularLL {

    static boolean search(Node head, int target) {

        if (head == null) {
            return false;
        }

        Node temp = head;

        do {
            if(temp.data == target) {
                return true;
            }

            temp = temp.next;

        }while(temp != head);

        return false;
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
        int[] nums = {10, 20, 40, 50, 60};

        Node head = createLL(nums);
        printLL(head);

        System.out.println();

        boolean ans = search(head, 200);
        System.out.println(ans);;
    }
}
