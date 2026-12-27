package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class PartitionList {
    
    public static Node partition(Node head, int x) {
        if(head == null) {
            return head;
        }

        Node smallerHead = new Node(-1);
        Node greaterHead = new Node(-1);

        Node smallerTail = smallerHead;
        Node greaterTail = greaterHead;

        Node temp = head;

        while(temp != null) {
            if(temp.data < x) {
                int data = temp.data;
                Node newNode = new Node(data);
                smallerTail.next = newNode;
                smallerTail = smallerTail.next;
            }else{
                int data = temp.data;
                Node newNode = new Node(data);
                greaterTail.next = newNode;
                greaterTail = greaterTail.next;
            }

            temp = temp.next;
        }

        smallerTail.next = greaterHead.next;
        head = smallerHead.next;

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

        head = partition(head, 4);
        printLL(head);
    }
}
