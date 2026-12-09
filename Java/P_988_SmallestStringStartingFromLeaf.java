import data_structures.TreeNode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class P_988_SmallestStringStartingFromLeaf {
    class Solution {
        public String smallestFromLeaf(TreeNode root) {
            List<String> list = new ArrayList<>();
            backtrack(list, new StringBuilder(), root);
            Collections.sort(list);
            return list.get(0);
        }

        private void backtrack(List<String> list, StringBuilder curr, TreeNode root) {
            char c = (char) (root.val + 'a');
            curr.insert(0, c);

            if (root.left == null && root.right == null) {
                list.add(curr.toString());
            }

            if (root.left != null) {
                backtrack(list, curr, root.left);
            }
            if (root.right != null) {
                backtrack(list, curr, root.right);
            }

            curr.deleteCharAt(0);
        }
    }

    class Solution2 {
        public String smallestFromLeaf(TreeNode root) {
            List<String> list = new ArrayList<>();
            backtrack(list, new ArrayList<>(), root);
            Collections.sort(list);
            return list.get(0);
        }

        private void backtrack(List<String> list, List<Character> curr, TreeNode root) {
            Character c = (char) (root.val + 'a');
            curr.add(c);

            if (root.left == null && root.right == null) {
                StringBuilder sb = new StringBuilder();
                for (int i = curr.size() - 1; i >= 0; i--) {
                    sb.append(curr.get(i));
                }
                list.add(sb.toString());
            }

            if (root.left != null) {
                backtrack(list, curr, root.left);
            }
            if (root.right != null) {
                backtrack(list, curr, root.right);
            }

            curr.remove(curr.size() - 1);
        }
    }

    // Level-order input for a left-leaning chain of n nodes, all with value 0: [0, 0, null, 0, null, ...]
    private static Integer[] deepLeftChain(int n) {
        Integer[] values = new Integer[1 + 2 * (n - 1)];
        values[0] = 0;
        for (int i = 1; i < values.length; i += 2) {
            values[i] = 0;
            values[i + 1] = null;
        }
        return values;
    }

    private static String describe(Integer[] input) {
        if (input.length > 50) {
            return "[deep left chain of all 0s, " + (input.length / 2 + 1) + " nodes]";
        }
        return Arrays.toString(input);
    }

    private static String shorten(String s) {
        return s.length() > 50 ? "\"a\" x " + s.length() : s;
    }

    // The default JVM stack is too small for recursion 8500 levels deep (test 11), so run the tests
    // on a thread with a larger stack, similar to LeetCode's judge
    public static void main(String[] args) throws InterruptedException {
        Thread testThread = new Thread(null, P_988_SmallestStringStartingFromLeaf::runTests, "tests", 64L * 1024 * 1024);
        testThread.start();
        testThread.join();
    }

    private static void runTests() {
        P_988_SmallestStringStartingFromLeaf outer = new P_988_SmallestStringStartingFromLeaf();

        Integer[][] inputs = {
                { 0, 1, 2, 3, 4, 3, 4 },                     // LeetCode example 1
                { 25, 1, 3, 1, 3, 0, 2 },                    // LeetCode example 2: greedy "pick smaller child" fails
                { 2, 2, 1, null, 1, 0, null, 0 },            // LeetCode example 3
                { 0 },                                       // single node: root is the leaf
                { 1, 0 },                                    // two nodes: leaf-to-root order matters ("ab", not "ba")
                { 0, 1, 2 },                                 // two leaves of equal length
                { 0, null, 1, null, 2 },                     // right-skewed chain
                { 0, 0, 0, null, null, 0 },                  // "aa" vs "aaa": shorter prefix wins
                { 1, 0, 0, null, null, 0 },                  // "ab" vs "aab": deeper leaf wins
                { 0, 1, 1, 3, 2, 3, 3 },                     // multiple branches, siblings must not leak letters
                deepLeftChain(8500)                          // max-depth chain: tests recursion depth
        };
        String[] expected = {
                "dba",
                "adz",
                "abc",
                "a",
                "ab",
                "ba",
                "cba",
                "aa",
                "aab",
                "cba",
                "a".repeat(8500)
        };

        String[] names = { "Solution", "Solution2" };
        int[] passCounts = new int[names.length];

        for (int s = 0; s < names.length; s++) {
            System.out.printf("Running tests for P_988_SmallestStringStartingFromLeaf.%s.smallestFromLeaf\n\n", names[s]);
            for (int i = 0; i < inputs.length; i++) {
                TreeNode root = TreeNode.buildTree(inputs[i]);
                String actual;
                try {
                    switch (s) {
                        case 0: actual = outer.new Solution().smallestFromLeaf(root); break;
                        default: actual = outer.new Solution2().smallestFromLeaf(root); break;
                    }
                } catch (StackOverflowError e) {
                    actual = "StackOverflowError";
                }
                boolean ok = expected[i].equals(actual);
                if (ok) passCounts[s]++;
                System.out.printf("Test %d: input=%s => expected=%s, actual=%s => %s\n",
                        i + 1, describe(inputs[i]), shorten(expected[i]), shorten(actual), ok ? "PASS" : "FAIL");
            }
            if (s < names.length - 1) System.out.println("\n" + "=".repeat(50) + "\n");
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("Overall Summary:");
        for (int s = 0; s < names.length; s++) {
            System.out.printf("%s.smallestFromLeaf: %d/%d tests passed\n", names[s], passCounts[s], inputs.length);
        }
    }
}
