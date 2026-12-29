package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

/**
 * Approach: Iterative Linked List Traversal
 *
 * 1. Retain M nodes.
 * 2. Skip the next N nodes.
 * 3. Connect the retained node to the remaining list.
 *
 * TC: O(L)
 * SC: O(1)
 */


public class DeleteNNodesAfterMNodes {

    public static Node linkdelete(Node head, int M, int N) {

        if(head == null || M == 0) {
            return null;
        }

        if(N == 0) {
            return head;
        }

        Node curr = head;

        while(curr != null) {
            
            for (int i = 1; i < M && curr.next != null; i++) {
                curr = curr.next;
            }

            Node prev = curr;
            curr = curr.next;

            for (int i = 0; i < N && curr != null; i++) {
                curr = curr.next;
            }

            prev.next = curr;
        }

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
        int[] nums = {10, 20, 30, 40, 50, 60, 70};
        Node head = createLL(nums);

        Node ans =  linkdelete(head, 3, 2);
        printLL(ans);
    } 
}
