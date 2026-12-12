package Recursion;

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val; 
    }

    Node(int val, Node next) {
        this.val = val; 
        this.next = next; 
    }
}

/**
 * Approach: Recursion
 *
 * 1. Base case: If the list is empty or contains only one node,
 *    return the head without swapping.
 *
 * 2. Store the first and second nodes of the current pair.
 *
 * 3. Recursively swap the remaining nodes after the second node.
 *
 * 4. Connect the first node to the recursively swapped remaining list.
 *
 * 5. Connect the second node to the first node.
 *
 * 6. Return the second node as the new head of the current pair.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N) - Recursion Stack
 */
 
public class SwapNodesInPair {

    public static Node create(int[] nums) {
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

    public static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val +"->");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static Node swapPairs(Node head) {
        return solve(head);
    }

    public static Node solve(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node first = head;
        Node second = head.next;

        Node remaining = solve(second.next);

        first.next = remaining;
        second.next= first;

        return second;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};

        Node head = create(nums);

        Node ans = swapPairs(head);
        printList(ans);
    }
}
