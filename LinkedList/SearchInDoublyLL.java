package LinkedList;

public class SearchInDoublyLL {

    static boolean search(Node head, int target) {

        if (head == null) {
            return false;
        }

        Node temp = head;

        while (temp != null) {
            if(temp.data == target) {
                return true;
            }
            temp = temp.next;
        }

        return false;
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
        boolean ans = search(head, 6);
        System.out.println(ans);
    }
}
