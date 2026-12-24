import data_structures.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class P_226_InvertBinaryTree {
    /*
    Recursive DFS.

    Time: O(n), where n is the number of nodes; each node is visited once
    Space: O(h), where h is the height of the tree, for the recursion stack (O(log n) balanced, O(n) skewed)
    */
    class Solution {
        public TreeNode invertTree(TreeNode root) {
            dfs(root);
            return root;
        }

        private void dfs(TreeNode root) {
            if (root == null) {
                return;
            }
            TreeNode temp = root.left;
            root.left = root.right;
            root.right = temp;

            dfs(root.left);
            dfs(root.right);
        }
    }

    /*
    Iterative BFS.

    Time: O(n), where n is the number of nodes; each node is enqueued and polled once
    Space: O(w), where w is the maximum width of the tree (up to ~n/2 for a complete tree)
    */
    public TreeNode v2(TreeNode root) {
        if (root == null) {
            return null;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                TreeNode temp = node.left;
                node.left = node.right;
                node.right = temp;

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
        }

        return root;
    }

    // Full level-order serialization with trailing nulls trimmed (LeetCode format)
    private static Integer[] serialize(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) {
                out.add(null);
            } else {
                out.add(node.val);
                q.add(node.left);
                q.add(node.right);
            }
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) {
            out.remove(out.size() - 1);
        }
        return out.toArray(new Integer[0]);
    }

    public static void main(String[] args) {
        P_226_InvertBinaryTree outer = new P_226_InvertBinaryTree();

        // Test cases: {input level-order array, expected level-order array}
        Integer[][][] tests = new Integer[][][] {
                { { 4, 2, 7, 1, 3, 6, 9 }, { 4, 7, 2, 9, 6, 3, 1 } },   // LeetCode example 1
                { { 2, 1, 3 }, { 2, 3, 1 } },                           // LeetCode example 2
                { {}, {} },                                             // empty tree
                { { 1 }, { 1 } },                                       // single node
                { { 1, 2 }, { 1, null, 2 } },                           // only left child
                { { 1, null, 2 }, { 1, 2 } },                           // only right child
                { { 1, 2, null, 3, null, 4 }, { 1, null, 2, null, 3, null, 4 } }, // left-skewed chain
                { { 1, 2, 3, null, 4, 5 }, { 1, 3, 2, null, 5, 4 } },   // uneven shape
                { { -1, -2, 0 }, { -1, 0, -2 } }                        // negative values
        };

        System.out.println("Running tests for P_226_InvertBinaryTree.invertTree\n");
        int pass = 0;
        for (int i = 0; i < tests.length; i++) {
            Integer[] input = tests[i][0];
            Integer[] expected = tests[i][1];
            TreeNode root = TreeNode.buildTree(input);
            Integer[] actual = serialize(outer.new Solution().invertTree(root));

            boolean ok = Arrays.equals(expected, actual);
            if (ok)
                pass++;
            System.out.printf("Test %d: input=%s => expected=%s, actual=%s => %s\n",
                    i + 1, Arrays.toString(input), Arrays.toString(expected),
                    Arrays.toString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_226_InvertBinaryTree.v2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            Integer[] input = tests[i][0];
            Integer[] expected = tests[i][1];
            TreeNode root = TreeNode.buildTree(input);
            Integer[] actual = serialize(outer.v2(root));

            boolean ok = Arrays.equals(expected, actual);
            if (ok)
                pass2++;
            System.out.printf("Test %d: input=%s => expected=%s, actual=%s => %s\n",
                    i + 1, Arrays.toString(input), Arrays.toString(expected),
                    Arrays.toString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("invertTree: %d/%d tests passed\n", pass, tests.length);
        System.out.printf("v2: %d/%d tests passed\n", pass2, tests.length);
    }
}
