package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class PalindromeLinkedList {

    /**
     * Approach: Slow & Fast Pointers + Reversing Second Half
     *
     * 1. Find the middle using slow and fast pointers.
     * 2. Reverse the second half of the linked list.
     * 3. Compare the first half with the reversed second half.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */

    public static boolean isPalindrome(Node head) {

        if (head == null) {
            return true;
        }

        Node slow = head;
        Node fast = head;

        while(fast.next != null && fast.next.next!= null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node reversedHalf = reverseList(slow.next);
        Node first = head;
        Node second = reversedHalf;

        while(second != null) {
            if (first.data != second.data) {
                return false;
            }

            first = first.next;
            second = second.next;
        }

        return true;
    }

    /** 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */

    public static boolean isPalindrome1(Node head) {

        if(head == null) {
            return true;
        }

        // Copy the original linked list
        Node copyHead = new Node(head.data);
        Node temp = head.next;
        Node copyTail = copyHead;

        while(temp != null) {
            copyTail.next = new Node(temp.data);
            copyTail = copyTail.next;
            temp = temp.next;
        }

        // Reverse the original linked list
        Node reverseHead = reverseList(head);

        // Compare both lists
        while(copyHead != null) {
            if(copyHead.data != reverseHead.data) {
                return false;
            }

            copyHead = copyHead.next;
            reverseHead = reverseHead.next;
        }

        return true;
    }

    public static Node reverseList(Node head) {

        Node prev = null;
        Node curr = head;

        while(curr != null) {
            Node front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }

        return prev;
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
        int[] nums = {1, 2, 2, 1};
        Node head = createLL(nums);

        boolean ans =  isPalindrome(head);
        System.out.println(ans);
    }
}
