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
 * Approach: Iterative (Single Pointer)
 *
 * Since the linked list is sorted, duplicate elements
 * are adjacent.
 *
 * If current and next nodes have equal values,
 * skip the next node.
 *
 * Otherwise, move the current pointer forward.
 *
 * TC: O(n)
 * SC: O(1)
 */

public class RemoveDupFromSortedList {

    public static Node deleteDuplicates(Node head) {
        if(head == null) {
            return head;
        }

        Node temp = head;

        while(temp != null) {
            if(temp.next != null && temp.data == temp.next.data) {
                temp.next = temp.next.next;
            }else{
                temp = temp.next;
            }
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
        int[] nums = {1, 2, 3, 3, 4, 5, 5};
        Node head = createLL(nums);

        head = deleteDuplicates(head);
        printLL(head);
    }
}
