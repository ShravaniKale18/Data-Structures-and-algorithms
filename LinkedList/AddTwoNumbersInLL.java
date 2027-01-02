package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

/** 
 * Approach: Iterative approach to add two numbers represented by linked lists
 * 
 * Time Complexity: O(max(N, M)) 
 * Space Complexity: O(max(N, M))
 */

public class AddTwoNumbersInLL {
    public static Node addTwoNumbers(Node l1, Node l2) {

        int carry = 0;
        int sum = 0;
        Node dummyHead = new Node(0);
        Node ans = dummyHead;

        while(l1 != null || l2 != null || carry != 0) {
            int val1= 0 ;
            int val2 = 0;

            if(l1 != null) {
                val1 = l1.data;
                l1 = l1.next;
            }

            if(l2 != null) {
                val2 = l2.data;
                l2 = l2.next;
            }

            sum = val1 + val2 + carry;
            int digit = sum % 10;
            carry = sum / 10;

            Node newNode = new Node(digit);
            ans.next = newNode;
            ans = ans.next;
        }

        return dummyHead.next;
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

    public static void printLL(Node head) {

        while (head != null) {
            System.out.print(head.data + "->");
            head = head.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 4, 3};
        int[] nums2 = {5, 6, 4};

        Node l1 = createLL(nums1);
        Node l2 = createLL(nums2);

        Node result = addTwoNumbers(l1, l2);

        printLL(result);
    }
}
