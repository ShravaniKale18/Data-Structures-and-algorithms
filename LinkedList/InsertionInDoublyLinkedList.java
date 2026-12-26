package LinkedList;

class Node{
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class InsertionInDoublyLinkedList {

    static Node insertAtHead(Node head, int data) {
        if (head == null) {
            return new Node(data);
        }

        Node newNode = new Node(data);
        newNode.next = head;
        head.prev = newNode;
        newNode.prev = null;

        return head.prev;
    }

    static Node insertAtTail(Node head, int data) {
        if (head == null) {
            return new Node(data);
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        Node newNode = new Node(data);
        temp.next = newNode;
        newNode.prev = temp;
        newNode.next = null;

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

    static Node insertAtAnyPos(Node head, int data, int pos) {
        if(head == null) {
            return new Node(data);
        }

        if (pos < 0) {
            return null;
        }

        if(pos == 1) {
            return insertAtHead(head, data);
        }

        Node temp = head;
        int cnt = 1;

        while (cnt < pos - 1 && temp != null) {
            cnt++;
            temp = temp.next;
        }

        Node newNode = new Node(data);
        Node front = temp.next;
        temp.next = newNode;
        newNode.prev = temp;
        newNode.next = front;
        front.prev = newNode;

        return head;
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
        head = insertAtHead(head, 10);
        head = insertAtTail(head, 20);
        head = insertAtAnyPos(head, 10, 2);
    }
}
