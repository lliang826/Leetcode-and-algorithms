import data_structures.TreeNode;

public class P_235_LowestCommonAncestorOfABinarySearchTree {
    /*
    My solution: use the BST property to decide where p and q live relative to the current node.
    1. If p and q are in different subtrees, the current node is the LCA.
    2. If p and q are in the same subtree, the current node is NOT the LCA, so recurse into that subtree.
    3. If one of p or q is the current node, the current node is the LCA.

    Time: O(h), where h is the height of the tree; we follow a single root-to-node path (O(n) if skewed)
    Space: O(h) for the recursion stack
    */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }

        if (root == p || root == q) {
            return root;
        }

        if (p.val < root.val && q.val > root.val || p.val > root.val && q.val < root.val) {
            return root;
        }

        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }

        return lowestCommonAncestor(root.right, p, q);
    }

    /*
    Second solution: the general binary tree approach (same as LeetCode 236), which ignores the BST ordering.
    Search both subtrees for p and q:
    1. If p is found in one subtree and q in the other, the current node is the LCA.
    2. If both are found in the same subtree, the LCA is whatever that subtree returned.
    3. If either p or q is the current node, the current node is the LCA.

    Time: O(n), where n is the number of nodes; without using the BST property we may visit every node
    Space: O(h) for the recursion stack, where h is the height of the tree (O(n) if skewed)
    */
    public TreeNode v2(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }

        if (root == p || root == q) {
            return root;
        }

        TreeNode left = v2(root.left, p, q);
        TreeNode right = v2(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        if (left != null && right == null) {
            return left;
        }

        return right;
    }

    public static void main(String[] args) {
        P_235_LowestCommonAncestorOfABinarySearchTree solver = new P_235_LowestCommonAncestorOfABinarySearchTree();

        // Test cases: {tree (level order), p value, q value, expected LCA value}
        Object[][] tests = new Object[][] {
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 2, 8, 6 },  // split at root
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 2, 4, 2 },  // p is ancestor of q
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 3, 5, 4 },  // deep split
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 0, 5, 2 },  // split in left subtree
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 7, 9, 8 },  // split in right subtree
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 5, 3, 4 },  // p > q ordering
                { new Integer[] { 2, 1 }, 2, 1, 2 },                                  // root is p
                { new Integer[] { 2, 1 }, 1, 2, 2 },                                  // root is q
                { new Integer[] { 1, null, 2, null, 3, null, 4 }, 3, 4, 3 },          // right-skewed
                { new Integer[] { 4, 3, null, 2, null, 1 }, 1, 2, 2 },                // left-skewed
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 4, 3, 4 },  // q is ancestor of p (reversed roles)
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 6, 5, 6 },  // root is p, q is a deep leaf
                { new Integer[] { 6, 2, 8, 0, 4, 7, 9, null, null, 3, 5 }, 3, 7, 6 },  // leaves on opposite sides of root
                { new Integer[] { 10, 5, 15, 2, 8, null, null, null, null, 6, 9 }, 6, 9, 8 }, // go left, then right, then split
                { new Integer[] { 10, 5, 15, 2, 8, null, null, null, null, 6, 9 }, 2, 9, 5 }, // split one level below root
                { new Integer[] { 0, -5, 5, -10, -2, 3, 10 }, -10, -2, -5 },          // negative values
                { new Integer[] { 0, -5, 5, -10, -2, 3, 10 }, -2, 3, 0 },             // negative and positive split at 0
                { new Integer[] { 0, -1000000000, 1000000000 }, -1000000000, 1000000000, 0 }, // extreme values: (root-p)*(root-q) would overflow
        };

        System.out.println("Running tests for P_235_LowestCommonAncestorOfABinarySearchTree.lowestCommonAncestor\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            Integer[] values = (Integer[]) tests[i][0];
            int pVal = (int) tests[i][1];
            int qVal = (int) tests[i][2];
            int expected = (int) tests[i][3];

            TreeNode root = TreeNode.buildTree(values);
            TreeNode p = TreeNode.findNodeByValue(root, pVal);
            TreeNode q = TreeNode.findNodeByValue(root, qVal);
            TreeNode result = solver.lowestCommonAncestor(root, p, q);
            Integer actual = result == null ? null : result.val;

            boolean ok = actual != null && actual == expected;
            if (ok)
                pass1++;
            System.out.printf("Test %d: tree=%s, p=%d, q=%d => expected=%d, actual=%s => %s\n",
                    i + 1, java.util.Arrays.toString(values), pVal, qVal, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_235_LowestCommonAncestorOfABinarySearchTree.v2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            Integer[] values = (Integer[]) tests[i][0];
            int pVal = (int) tests[i][1];
            int qVal = (int) tests[i][2];
            int expected = (int) tests[i][3];

            TreeNode root = TreeNode.buildTree(values);
            TreeNode p = TreeNode.findNodeByValue(root, pVal);
            TreeNode q = TreeNode.findNodeByValue(root, qVal);
            TreeNode result = solver.v2(root, p, q);
            Integer actual = result == null ? null : result.val;

            boolean ok = actual != null && actual == expected;
            if (ok)
                pass2++;
            System.out.printf("Test %d: tree=%s, p=%d, q=%d => expected=%d, actual=%s => %s\n",
                    i + 1, java.util.Arrays.toString(values), pVal, qVal, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("lowestCommonAncestor: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("v2: %d/%d tests passed\n", pass2, tests.length);
    }
}
