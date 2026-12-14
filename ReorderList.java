
class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ReorderList {

    public static Node reorderList(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondhalf = slow.next;
        slow.next = null;

        secondhalf = reverseList(secondhalf);

        Node firsthalf = head;

        while (secondhalf != null) {
            Node temp1 = firsthalf.next;
            Node temp2 = secondhalf.next;

            firsthalf.next= secondhalf;
            secondhalf.next = temp1;

            firsthalf = temp1;
            secondhalf = temp2;
        }

        return head;
    }

    public static Node createList(int[] nums) {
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
            System.out.println(temp.data+"->");
            temp= temp.next;
        }

        System.out.println("null");
    }

    public static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = prev;

            prev = current;
            current = next;
        }

        return prev;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        Node head = createList(nums);
        Node ans = reorderList(head);

        printList(ans);
    }
}
