package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class MergeNodesInBetweenZero {

    public static Node mergeNode(Node head) {

        if (head == null) {
            return head;
        }

        Node dummy = new Node(-1);
        Node ansNode = dummy;
        Node temp = head.next;

        int val = 0;

        while (temp != null) {
            if(temp.data != 0) {
                val += temp.data;
            }else{
                Node newNode = new Node(val);
                ansNode.next = newNode;
                ansNode = ansNode.next;

                val = 0;
            }

            temp = temp.next;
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
        int[] nums = {0, 3, 1, 0, 4, 5, 2, 0};
        Node head = createLL(nums);

        Node ans =  mergeNode(head);
        printLL(ans);
    } 
}
