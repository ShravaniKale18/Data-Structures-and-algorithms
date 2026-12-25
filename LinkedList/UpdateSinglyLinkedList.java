package LinkedList;

public class UpdateSinglyLinkedList {

    public static Node updateList(Node head, int data, int pos) {

        if (head == null || pos <= 0) {
            return head;
        }

        Node temp = head;
        int cnt = 1;

        while (cnt < pos && temp != null) {
            cnt++;
            temp = temp.next;
        }

        if (temp == null) {
            return head;
        }

        temp.data = data;

        return head;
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

        while(head != null) {
            System.out.print(head.data + "->");
            head = head.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        Node head = createLL(nums);

        head = updateList(head, 15, 2);
        printLL(head);
    }

}
