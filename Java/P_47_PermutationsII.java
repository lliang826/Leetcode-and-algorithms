import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class P_47_PermutationsII {
    /*
    Backtracking. This problem is a followup to Leetcode 46; the input array may now
    contain duplicates. 

    The simplest approach is to do the exact same thing as Leetcode 46: have a boolean
    array to track which indices have been used. And we put all curr arrays into a set
    to filter out duplicates. This works, but it isn't an efficient solution since we 
    have to traverse and backtrack down every branch before filtering with the set
    (we could have avoided going down the unacceptable branches through pruning).

    For example, with this solution, the input of [7,7,7,7,7,7,7,7] builds 40,320
    permutations to only keep 1.

    Time: O(n * n!)
    - O(n!) for all possibilities/nodes
    - O(n + n + 1) => O(n) for the work at each node
        - O(n) for iterating through all the elements in the input array
        - O(1) amortized for adding an element to the current ArrayList
        - O(n) to copy curr into res

    Space: O(n) if we don't mention the results array
    - O(n) for the recursive call stack
    - O(n * n!) for the results array
    - O(n) for the boolean array
    */
    class Solution {
        public List<List<Integer>> permuteUnique(int[] nums) {
            Set<List<Integer>> res = new HashSet<>();
            backtrack(new ArrayList<>(), res, nums, new boolean[nums.length]);
            return new ArrayList<>(res);
        }

        private void backtrack(List<Integer> curr, Set<List<Integer>> res, int[] nums, boolean[] used) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            for (int i = 0; i < nums.length; i++) {
                if (!used[i]) {
                    curr.add(nums[i]);
                    used[i] = true;
                    backtrack(curr, res, nums, used);
                    curr.remove(curr.size() - 1);
                    used[i] = false;
                }
            }
        }
    }

    /*
    Backtracking with pruning to avoid duplicates. 

    We sort the input array, then use a local variable to track the last value tried
    in the current slot. If the next element has the same value, it would repeat the
    same subtree, so we don't go down that branch (pruned). Because "last" is local,
    each recursive call starts fresh, so equal values can still appear in later slots.

    The input array must be sorted so we can compare the current value with the 
    previous value. If there are duplicate values in the input array, sorting
    groups them together.

    Same time and space complexities as above (in the worst case scenario, there are
    no duplicates and all elements in the input array are different). But if there are
    duplicates, branches that cause duplicate permutations are pruned, which makes it
    much more efficient than the solution above. The sorting for this solution doesn't
    affect the time complexity because it's much smaller than the backtracking complexity.

    Time: O(n log n + n * n!) => O(n * n!)
    - O(n log n) to sort the input array
    - O(n!) for all possibilities/nodes
    - O(n + n + 1) => O(n) for the work at each node
        - O(n) for iterating through all the elements in the input array
        - O(1) amortized for adding an element to the current ArrayList
        - O(n) to copy curr into res

    Space: O(n) if we don't mention the results array
    - O(n) for the recursive call stack
    - O(n * n!) for the results array
    - O(n) for the boolean array
    */
    class Solution2 {
        public List<List<Integer>> permuteUnique(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            Arrays.sort(nums);
            backtrack(new ArrayList<>(), res, nums, new boolean[nums.length]);
            return res;
        }

        private void backtrack(List<Integer> curr, List<List<Integer>> res, int[] nums, boolean[] used) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            int last = Integer.MIN_VALUE;
            for (int i = 0; i < nums.length; i++) {
                if (used[i] || nums[i] == last) {
                    continue;
                }

                curr.add(nums[i]);
                used[i] = true;
                last = nums[i];
                backtrack(curr, res, nums, used);
                curr.remove(curr.size() - 1);
                used[i] = false;
            }
        }
    }

    /*
    Backtracking with pruning to avoid duplicates. Very similar to the solution
    above, but instead of using a local variable, we can simply use i - 1 to
    check the previous element.

    But the check includes a specific condition: !used[i - 1]. If the previous
    element was not used, but it has the same value as the current element, we
    skip the current subtree/branch because the previous element was backtracked
    (in the previous iteration, we undid the used[i] = true modification).
    If we have the opposite (the current element has the same value as the previous
    element, but the previous element was already used in an earlier slot),
    then we can use the current duplicate element in the current slot.

                []
         /      ✂️       \
        [1a]    [1b]      [2]
        /    \            /   ✂️
    [1a,1b] [1a,2]   [2,1a] [2,1b]

    Also requires sorting.

    Same time and space complexities as Solution2 above.
    */
    class Solution3 {
        public List<List<Integer>> permuteUnique(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            Arrays.sort(nums);
            backtrack(new ArrayList<>(), res, nums, new boolean[nums.length]);
            return res;
        }

        private void backtrack(List<Integer> curr, List<List<Integer>> res, int[] nums, boolean[] used) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            for (int i = 0; i < nums.length; i++) {
                if (used[i]) {
                    continue;
                }
                if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                    continue;
                }

                curr.add(nums[i]);
                used[i] = true;
                backtrack(curr, res, nums, used);
                curr.remove(curr.size() - 1);
                used[i] = false;
            }
        }
    }

    /*
    Backtracking with pruning to avoid duplicates.

    For this solution, we can use a hashmap to store the counts/frequencies of each
    integer in the input array. When we build our possibility tree during backtracking,
    we never run into duplicate subtrees because we iterate through the unique values
    in the hashmap keys. If a key has a count greater than 1, that key can appear in
    multiple slots.

    Same time and space complexities as Solution2 and Solution3 above, but this
    solution doesn't require sorting.
    */
    class Solution4 {
        public List<List<Integer>> permuteUnique(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            Map<Integer, Integer> map = new HashMap<>();
            for (int i : nums) {
                map.put(i, map.getOrDefault(i, 0) + 1);
            }
            backtrack(new ArrayList<>(), res, nums, map);
            return res;
        }

        private void backtrack(List<Integer> curr, List<List<Integer>> res, int[] nums, Map<Integer, Integer> map) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            for (int i : map.keySet()) {
                if (map.get(i) == 0) {
                    continue;
                }

                curr.add(i);
                map.put(i, map.get(i) - 1);
                backtrack(curr, res, nums, map);
                curr.remove(curr.size() - 1);
                map.put(i, map.get(i) + 1);
            }
        }
    }

    private static int factorial(int n) {
        int result = 1;
        for (int k = 2; k <= n; k++) {
            result *= k;
        }
        return result;
    }

    // Number of unique permutations: n! / (c1! * c2! * ...), where each c is how many times a value repeats
    private static int uniqueCount(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        int result = factorial(nums.length);
        for (int c : counts.values()) {
            result /= factorial(c);
        }
        return result;
    }

    /*
    Order-independent check: the output is correct iff it has exactly uniqueCount(nums) lists,
    no duplicates, and every list is a rearrangement of nums.
    */
    private static boolean isValid(int[] nums, List<List<Integer>> actual) {
        if (actual.size() != uniqueCount(nums)) {
            return false;
        }

        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        Set<List<Integer>> unique = new HashSet<>();

        for (List<Integer> perm : actual) {
            int[] sortedPerm = perm.stream().mapToInt(Integer::intValue).toArray();
            Arrays.sort(sortedPerm);
            if (!Arrays.equals(sortedNums, sortedPerm) || !unique.add(perm)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        P_47_PermutationsII outer = new P_47_PermutationsII();

        int[][] tests = new int[][] {
                // LeetCode examples
                { 1, 1, 2 },
                { 1, 2, 3 },
                // Single element
                { 1 },
                // All duplicates: only one unique permutation
                { 1, 1 },
                { 2, 2, 2 },
                // Duplicates not next to each other in the input
                { 1, 2, 1 },
                { 3, 3, 0, 3 },
                // Negative values and zeros, two pairs of duplicates
                { -1, -1, 0, 0 },
                { 1, 1, 2, 2 },
                // Three copies of one value mixed with distinct values: 5! / 3! = 20
                { 0, 1, 0, 0, 9 },
                // Max length (n = 8) with four pairs: 8! / (2!^4) = 2520
                { -10, 10, -10, 10, 0, 0, 5, 5 },
                // Max length, all distinct: 8! = 40320
                { 1, 2, 3, 4, 5, 6, 7, 8 },
                // Max length, all the same: 40320 generated, only 1 unique
                { 7, 7, 7, 7, 7, 7, 7, 7 }
        };

        System.out.println("Running tests for P_47_PermutationsII.Solution.permuteUnique\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution solver = outer.new Solution();
            List<List<Integer>> actual = solver.permuteUnique(nums);

            boolean ok = isValid(nums, actual);
            if (ok)
                pass1++;
            int expectedCount = uniqueCount(nums);
            String output = expectedCount <= 6 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), expectedCount, actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_47_PermutationsII.Solution2.permuteUnique\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution2 solver = outer.new Solution2();
            // Pass a copy since Solution2 sorts nums in place
            List<List<Integer>> actual = solver.permuteUnique(nums.clone());

            boolean ok = isValid(nums, actual);
            if (ok)
                pass2++;
            int expectedCount = uniqueCount(nums);
            String output = expectedCount <= 6 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), expectedCount, actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_47_PermutationsII.Solution3.permuteUnique\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution3 solver = outer.new Solution3();
            // Pass a copy since Solution3 sorts nums in place
            List<List<Integer>> actual = solver.permuteUnique(nums.clone());

            boolean ok = isValid(nums, actual);
            if (ok)
                pass3++;
            int expectedCount = uniqueCount(nums);
            String output = expectedCount <= 6 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), expectedCount, actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_47_PermutationsII.Solution4.permuteUnique\n");
        int pass4 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution4 solver = outer.new Solution4();
            List<List<Integer>> actual = solver.permuteUnique(nums);

            boolean ok = isValid(nums, actual);
            if (ok)
                pass4++;
            int expectedCount = uniqueCount(nums);
            String output = expectedCount <= 6 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), expectedCount, actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution.permuteUnique: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("Solution2.permuteUnique: %d/%d tests passed\n", pass2, tests.length);
        System.out.printf("Solution3.permuteUnique: %d/%d tests passed\n", pass3, tests.length);
        System.out.printf("Solution4.permuteUnique: %d/%d tests passed\n", pass4, tests.length);
    }
}
