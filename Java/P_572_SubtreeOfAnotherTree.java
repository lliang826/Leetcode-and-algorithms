import data_structures.TreeNode;

public class P_572_SubtreeOfAnotherTree {
    class Solution {
        public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            if (root == null) {
                return false;
            }

            if (root.val == subRoot.val) {
                if (isSameTree(root, subRoot)) {
                    return true;
                }
            }

            boolean left = isSubtree(root.left, subRoot);
            boolean right = isSubtree(root.right, subRoot);

            return left || right;
        }

        private boolean isSameTree(TreeNode root, TreeNode subRoot) {
            if ((root != null && subRoot == null) || root == null && subRoot != null) {
                return false;
            }

            if (root == null && subRoot == null) {
                return true;
            }

            if (root.val != subRoot.val) {
                return false;
            }

            boolean left = isSameTree(root.left, subRoot.left);
            boolean right = isSameTree(root.right, subRoot.right);

            return left && right;
        }
    }

    public static void main(String[] args) {
        P_572_SubtreeOfAnotherTree outer = new P_572_SubtreeOfAnotherTree();

        // Test cases: {root (level order), subRoot (level order), expected, description}
        Object[][] tests = new Object[][] {
                { new Integer[] { 3, 4, 5, 1, 2 }, new Integer[] { 4, 1, 2 }, true, "LeetCode example 1" },
                { new Integer[] { 3, 4, 5, 1, 2, null, null, null, null, 0 }, new Integer[] { 4, 1, 2 }, false,
                        "LeetCode example 2: extra node below the match" },
                { new Integer[] { 1 }, new Integer[] { 1 }, true, "single nodes, equal" },
                { new Integer[] { 1 }, new Integer[] { 2 }, false, "single nodes, different" },
                { new Integer[] { 1, 2, 3 }, new Integer[] { 1, 2, 3 }, true, "the whole tree is the match" },
                { new Integer[] { 1, 1, null, null, 2 }, new Integer[] { 1, null, 2 }, true,
                        "values match at the root but the real match is deeper" },
                { new Integer[] { 1, 2, 3, null, null, 4, 5 }, new Integer[] { 3, 4, 5 }, true,
                        "match only in the right subtree" },
                { new Integer[] { 1, 2, 3 }, new Integer[] { 3 }, true, "match is a leaf" },
                { new Integer[] { 1, 2, 3 }, new Integer[] { 1, 2 }, false, "subRoot is missing a child" },
                { new Integer[] { 1, 2 }, new Integer[] { 1, null, 2 }, false, "same values, different structure" },
                { new Integer[] { 1 }, new Integer[] { 1, 2, 3 }, false, "subRoot is larger than root" },
                { new Integer[] { 12 }, new Integer[] { 2 }, false, "12 vs 2: breaks naive string serialization" },
                { new Integer[] { 1, 1, null, 1, null, 1 }, new Integer[] { 1, 1, null, 1 }, true,
                        "skewed tree with duplicate values" },
                { new Integer[] { -1, -4, 8 }, new Integer[] { -4 }, true, "negative values" }
        };

        System.out.println("Running tests for P_572_SubtreeOfAnotherTree.isSubtree\n");
        int pass = 0;
        for (int i = 0; i < tests.length; i++) {
            Integer[] rootValues = (Integer[]) tests[i][0];
            Integer[] subRootValues = (Integer[]) tests[i][1];
            boolean expected = (boolean) tests[i][2];

            Solution solution = outer.new Solution();
            boolean actual = solution.isSubtree(TreeNode.buildTree(rootValues), TreeNode.buildTree(subRootValues));

            boolean ok = expected == actual;
            if (ok)
                pass++;
            System.out.printf("Test %d (%s): root=%s, subRoot=%s => expected=%s, actual=%s => %s\n",
                    i + 1, tests[i][3], java.util.Arrays.toString(rootValues),
                    java.util.Arrays.toString(subRootValues), expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("isSubtree: %d/%d tests passed\n", pass, tests.length);
    }
}
