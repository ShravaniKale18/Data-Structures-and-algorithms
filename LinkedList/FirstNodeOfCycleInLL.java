
package LinkedList;

import java.util.HashMap;
import java.util.Map;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class FirstNodeOfCycleInLL {

    // Find the first node of cycle using HashMap
    public static Node cycleStart(Node head) {

        if (head == null) {
            return null;
        }

        Map<Node, Boolean> map = new HashMap<>();

        Node temp = head;

        while (temp != null) {

            if (map.containsKey(temp)) {
                return temp;
            }

            map.put(temp, true);
            temp = temp.next;
        }

        return null;
    }

    // Create Linked List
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

    public static void createCycle(Node head, int position) {

        if (head == null || position < 0) {
            return;
        }

        Node temp = head;
        Node cycleNode = null;

        int count = 0;

        while (temp.next != null) {

            if (count == position) {
                cycleNode = temp;
            }

            temp = temp.next;
            count++;
        }

        if (count == position) {
            cycleNode = temp;
        }

        if (cycleNode != null) {
            temp.next = cycleNode;
        }
    }

    public static void printLL(Node head) {

        while (head != null) {

            System.out.print(head.data + "->");
            head = head.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50, 60, 70};

        Node head = createLL(nums);

        createCycle(head, 2);

        Node ans = cycleStart(head);

        if (ans != null) {

            System.out.println("Cycle detected!");
            System.out.println(
                "Cycle starts at node with data: " + ans.data
            );

        } else {

            System.out.println("No cycle found.");
        }
    }
}
