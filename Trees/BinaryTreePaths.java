package Trees;

import java.util.ArrayList;
import java.util.List;

class Node{
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data =  data;
        this.left = null;
        this.right = null;
    }
}


public class BinaryTreePaths {

    public static List<String> paths(Node root) {
        List<String> ans = new ArrayList<>();

        solve(root, "", ans);

        return ans;
    }

    public static void solve(Node root, String path, List<String> ans) {
        if (root == null) {
            return;
        }

        if (path.isEmpty()) {
            path += root.data;
        }else{
            path += "->" + root.data;
        }

        if (root.left == null && root.right == null) {
            ans.add(path);
            return;
        }

        solve(root.left, path, ans);
        solve(root.right, path, ans);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(10);
        root.left.left = new Node(2);
        root.right = new Node(5);
        root.right.left = new Node(10);
        root.right.right = new Node(9);

        List<String> ans = paths(root);

        System.out.println(ans);
    }
}
