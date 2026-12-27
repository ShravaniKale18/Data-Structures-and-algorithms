package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class UpdateDataInCircularLL {

    static Node updateData(Node head, int data, int pos) {
        if (pos <= 0) {
            return null;
        }

        if (head == null) {
            return head;
        }

        Node temp = head;
        int cnt = 1;

        do {
            if(cnt == pos) {
                temp.data = data;
                return head;
            }

            cnt++;
            temp = temp.next;
        }while(temp != head);

        return head;
    }

    static Node createLL(int[] nums) {
        if(nums.length == 0) {
            return null;
        }

        Node head = new Node(nums[0]);
        Node temp = head;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i]);
            temp.next = newNode;
            temp = newNode;
        }

        temp.next = head;

        return head;
    }

    static void printLL(Node head) {
        if(head == null) {
            return;
        }

        Node temp = head;

        do{
            System.out.print(temp.data+"->"); 
            temp = temp.next;
        }while(temp != head);

    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6};

        Node head = createLL(nums);
        printLL(head);

        System.out.println();

        head = updateData(head, 20, 2);
        printLL(head);
    }
}
