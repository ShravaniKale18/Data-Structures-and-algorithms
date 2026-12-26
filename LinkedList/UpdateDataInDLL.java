package LinkedList;

class Node{
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class UpdateDataInDLL {

    static Node updateData(Node head, int data, int pos) {
        if (head == null) {
            return head;
        }

        Node temp = head;
        int cnt = 0;

        while(temp != null) {
            cnt++;

            if(cnt == pos) {
                temp.data = data;
            }

            temp = temp.next;
        }

        return head;
    }

    static Node createLL(int[] nums) {

        if (nums.length == 0) {
            return null;
        }


        Node curr = new Node(nums[0]);
        Node temp = curr;
        temp.prev = null;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i]);
            temp.next = newNode;
            newNode.prev = temp;
            temp = temp.next;
        }

        return curr;
    }

    static void printLL(Node head) {
        if (head == null) {
            return;
        }

        while(head != null)  {
            System.out.print(head.data+"<->");
            head = head.next;
        }

        System.out.print("null");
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
