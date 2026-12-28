package LinkedList;

class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


public class MergeTwoSortedList {

    public static Node mergeTwoLists(Node list1, Node list2) {

        if(list1 == null) {
            return list2;
        }

        if(list2 == null) {
            return list1;
        }

        Node dummy = new Node(-1);
        Node temp = dummy;

        while(list1 != null && list2 != null) {
            if(list1.data < list2.data) {
                temp.next = list1;
                list1 = list1.next;
            }else{
                temp.next = list2;
                list2 = list2.next;
            }

            temp = temp.next;
        }

        while(list1 != null) {
            temp.next = list1;
            temp = temp.next;
            list1 = list1.next;
        }

        while(list2 != null) {
            temp.next = list2;
            temp = temp.next;
            list2 = list2.next;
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

        int[] nums1 = {1, 2, 3, 4};
        int[] nums2 = {1, 3, 4, 5};

        Node head1 = createLL(nums1);
        Node head2 = createLL(nums2);

        Node merged = mergeTwoLists(head1, head2);
        printLL(merged);

    }
}
