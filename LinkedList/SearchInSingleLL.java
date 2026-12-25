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
 * Approach:
 *
 * 1. Traverse the entire linked list.
 * 2. Compare each node's data with the target.
 * 3. If a match is found, return true.
 * 4. If traversal finishes without a match, return false.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class SearchInSingleLL {

    public static boolean search(Node head, int target) {
        if (head == null) {
            return false;
        }

        while (head != null) {
            if(head.data == target) {
                return true;
            }
            head = head.next;
        }

        return false;
    }

    public static Node createLL(int[] nums) {

        if (nums.length == 0) {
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


    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        Node head = createLL(nums);

        System.out.println(search(head, 14));
        
    }

}
