
package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class PrintKthNodeFromEndLL {

    public static int print(Node head, int k) {

        if(head == null || k <= 0) {
            return -1;
        }

        Node slow = head;
        Node fast = head;

        for (int i = 0; i < k; i++) {
            if (fast == null) {
                return -1;
            }

            fast = fast.next;
        }

        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        return slow.data;
    }

    public static int print1(Node head, int k) {

        if (head == null || k <= 0) {
            return -1;
        }

        Node reverse = reverseList(head);
        Node temp = reverse;

        int cnt = 1;

        while (cnt < k && temp != null) {
            cnt++;
            temp = temp.next;
        }

        int result = -1;

        if (temp != null) {
            result = temp.data;
        }

        // Restore original linked list
        reverseList(reverse);

        return result;
    }

    public static Node reverseList(Node head) {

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

    public static Node createLL(int[] nums) {

        if (nums == null || nums.length == 0) {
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

        int[] nums = {1, 2, 3, 4, 5};
        int k = 2;

        Node head = createLL(nums);

        System.out.println("Original Linked List:");
        printLL(head);

        int value = print(head, k);

        System.out.println("Kth node from end: " + value);

        System.out.println("After operation:");
        printLL(head);
    }
}
