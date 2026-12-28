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
 * Approach: Floyd's Cycle Detection (Slow & Fast Pointers)
 *
 * 1. Slow moves one step; fast moves two steps.
 * 2. If both meet, a cycle exists.
 * 3. If fast reaches null, no cycle exists.
 *
 * TC: O(n)
 * SC: O(1)
 */

public class CheckCycleInLL {

    public static boolean hasCycle(Node head) {

        if(head == null) {
            return false;
        }

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                return true;
            }
        }

        return false;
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

    public static void createCycle(Node head) {

        Node tail = head;
        Node target = head.next; // Node containing 2

        while(tail.next != null) {
            tail = tail.next;
        }

        tail.next = target;
    }

    public static void printLL(Node head) {

        while(head != null) {
            System.out.print(head.data + "->");
            head = head.next;
        }

        System.out.println("null");
    }
    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4};
        Node head = createLL(nums);

        createCycle(head);

        boolean ans = hasCycle(head);
        System.out.println(ans);
    }
}
