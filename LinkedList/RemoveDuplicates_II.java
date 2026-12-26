package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class RemoveDuplicates_II {

    public static Node deleteDuplicates(Node head) {
        if (head == null) {
            return head;
        }

        Node dummy = new Node(-1);
        dummy.next = head;
        Node prev = dummy;
        Node curr = head;

        while (curr != null) {
            if (curr.next != null && curr.data == curr.next.data) {
                int duplicateValue = curr.data;

                while(curr != null && curr.data == duplicateValue) {
                    curr = curr.next;
                }

                prev.next = curr;
            }else{
                prev = curr;
                curr = curr.next;
            }
        }

        return dummy.next;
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
        int[] nums = {1, 1, 3, 3, 5};
        Node head = createLL(nums);

        printLL(head);

        head = deleteDuplicates(head);
        printLL(head); 
    }
}
