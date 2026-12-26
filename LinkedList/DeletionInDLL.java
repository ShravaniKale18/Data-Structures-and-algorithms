package LinkedList;

class Node{
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class DeletionInDLL {

    static Node deleteAtHead(Node head) {
        if(head == null) {
            return head;
        }

        head = head.next;

        if(head != null) {
            head.prev = null;
        }

        return head;
    }

    static Node deleteAtTail(Node head) {
        if (head == null) {
            return head;
        }

        if (head.next == null) {
            return null;
        }

        Node temp = head;

        while(temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;

        return head;
    }

    static Node deleteAtPos(Node head, int pos) {
        if (head == null) {
            return head;
        }

        if (pos == 1) {
            return deleteAtHead(head);
        }

        int cnt = 1;
        Node temp = head;

        while(cnt < pos - 1 && temp != null) {
            cnt++;
            temp = temp.next;
        }

        if(temp == null || temp.next == null) {
            return head;
        }

        Node delNode = temp.next;
        Node front = delNode.next;
        
        temp.next = front;

        if(front != null) {
            front.prev = temp;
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
        
        head = deleteAtPos(head, 2);
        printLL(head);
    }
}
