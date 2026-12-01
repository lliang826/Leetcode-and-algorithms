import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class P_46_Permutations {
    /*
    Backtracking is a form of DFS where each branch represents a different possibility,
    and we want to exhaust all possibilities.

    DFS: visit every node in the tree, and never visit a node more than once
    Backtracking: tree isn't given, it has to be interpreted based on the given problem.
    We visit every node in the tree, but if a condition is met, or if we know
    that the current branch cannot fulfill the condition (pruning) we "backtrack" to a
    previously visited node by undoing the modification to the current node, then go
    down another branch

    Backtracking is an efficient way to solve a problem through exhaustive search, but
    because going through all possibilities usually produces exponential time complexities,
    backtracking problems usually have small input constraints (n <= ~15).

    Template:

    // let curr represent the thing you are building
    // it could be an array or a combination of variables

    function backtrack(curr) {
        if (base case) {
            Increment or add to answer
            return
        }

        for (iterate over input) {
            Modify curr
            backtrack(curr)
            Undo whatever modification was done to curr
        }
    }



    For this problem, because we want to find all permutations of the integers in the
    input array, we can apply backtracking. 

    The base case is when the length of the current ArrayList is equal to the length of
    the input array (a permutation has all the same elements as the original array, just
    in different order, so the length is the same).

    We can iterate through the input array, and if an element isn't in the current array,
    we add it to the current array. Then we call the backtrack method recursively, and
    then we undo the modification to curr, which is to remove the element that we added.

    Time: O(number of nodes) * O(work per node) => O(n! * n^2)
    - O(n!) to find all the possibilities/nodes
      - (n options for index 0, n - 1 for index 1, n - 2 for index 2, etc.)
    - O(n * n * 1) => O(n^2) for work per node
      - for loop to iterate through all elements in the input array
      - for each element, the method contains() is O(n) because we have to check all 
      elements in the array if the given element exists
      - adding and deleting an element from an ArrayList is amortized O(1)

    Space: O(n! * n + n) => O(n! * n)
    - O(n! * n) for the result 2D array, which has n elements in each inner array
    - O(n) for the recursion call stack
    */
    class Solution {
        List<List<Integer>> res = new ArrayList<>();
        int[] nums;

        public List<List<Integer>> permute(int[] nums) {
            this.nums = nums;
            backtrack(new ArrayList<>());
            return res;
        }

        private void backtrack(List<Integer> curr) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            for (int i : nums) {
                if (!curr.contains(i)) {
                    curr.add(i);
                    backtrack(curr);
                    curr.remove(curr.size() - 1);
                }
            }
        }
    }

    /*
    Pretty similar to the solution above, but with a major time complexity improvement:
    instead of using the contains() method when checking for an element's existence in
    an array, we can instead use a hashset, which brings the existence check from O(n)
    down to O(1) constant time.

    This solution has a better big O time complexity, but given the input size from the
    problem constraints, it's slower than the solution above on Leetcode because of
    hashing overhead.

    Also, instead of using class variables, we use method parameters.

    Time: O(number of nodes) * O(work per node) => O(n! * n)
    Space: O(n! * n + n + n) => O(n! * n)
    - O(n! * n) for the results array
    - O(n) for the recursion call stack
    - O(n) for the hashset
    */
    class Solution2 {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            backtrack(new ArrayList<>(), res, nums, new HashSet<>());
            return res;
        }

        private void backtrack(List<Integer> curr, List<List<Integer>> res, int[] nums, Set<Integer> set) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            for (int i = 0; i < nums.length; i++) {
                if (!set.contains(nums[i])) {
                    curr.add(nums[i]);
                    set.add(nums[i]);
                    backtrack(curr, res, nums, set);
                    curr.remove(curr.size() - 1);
                    set.remove(nums[i]);
                }
            }
        }
    }

    /*
    Identical to Solution2 above, but it uses class variables instead of method parameters.

    Same time and space complexities.
    */
    class Solution3 {
        List<List<Integer>> res = new ArrayList<>();
        int[] nums;

        public List<List<Integer>> permute(int[] nums) {
            this.nums = nums;
            backtrack(new ArrayList<>(), new HashSet<>());
            return res;
        }

        private void backtrack(List<Integer> curr, Set<Integer> set) {
            if (curr.size() == nums.length) {
                res.add(new ArrayList<>(curr));
                return;
            }

            for (int i : nums) {
                if (!set.contains(i)) {
                    curr.add(i);
                    set.add(i);
                    backtrack(curr, set);
                    curr.remove(curr.size() - 1);
                    set.remove(i);
                }
            }
        }
    }

    /*
    The cleanest and most optimal approach. Instead of using a hashset, we can use a boolean
    array to track which indices from the input array are used or not. This boolean array
    replaces the hashset, and it's faster because no hash codes are needed.

    This boolean array approach is also the only one that works if the input array contains
    duplicate values. The previous HashSet approaches do not allow duplicate values, so we
    must check the indices like we do here.

    Same time and space complexities as Solution2 and Solution3. 
    */
    class Solution4 {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            backtrack(new ArrayList<>(), res, nums, new boolean[nums.length]);
            return res;
        }

        private void backtrack(List<Integer> curr, List<List<Integer>> res, int[] nums, boolean[] used) {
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

    private static int factorial(int n) {
        int result = 1;
        for (int k = 2; k <= n; k++) {
            result *= k;
        }
        return result;
    }

    /*
    Order-independent check: since nums has distinct values, the output is correct iff it has exactly n! lists,
    no duplicates, and every list is a rearrangement of nums.
    */
    private static boolean isValid(int[] nums, List<List<Integer>> actual) {
        if (actual.size() != factorial(nums.length)) {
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
        P_46_Permutations outer = new P_46_Permutations();

        int[][] tests = new int[][] {
                // LeetCode examples
                { 1, 2, 3 },
                { 0, 1 },
                { 1 },
                // Negative values
                { -1, 5 },
                // Unsorted input: output must still contain every ordering
                { 3, 1, 2 },
                // Boundary values from constraints (-10 <= nums[i] <= 10)
                { -10, 0, 10 },
                // Larger inputs: 24 and 120 permutations
                { 1, 2, 3, 4 },
                { 5, 4, 6, 2, 1 },
                // Max length (n = 6): 720 permutations
                { 1, 2, 3, 4, 5, 6 },
                { -10, -5, 0, 5, 10, 7 }
        };

        System.out.println("Running tests for P_46_Permutations.Solution.permute\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            // Fresh instance per test since Solution stores results in fields
            Solution solver = outer.new Solution();
            List<List<Integer>> actual = solver.permute(nums);

            boolean ok = isValid(nums, actual);
            if (ok)
                pass1++;
            String output = nums.length <= 3 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), factorial(nums.length), actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_46_Permutations.Solution2.permute\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution2 solver = outer.new Solution2();
            List<List<Integer>> actual = solver.permute(nums);

            boolean ok = isValid(nums, actual);
            if (ok)
                pass2++;
            String output = nums.length <= 3 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), factorial(nums.length), actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_46_Permutations.Solution3.permute\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution3 solver = outer.new Solution3();
            List<List<Integer>> actual = solver.permute(nums);

            boolean ok = isValid(nums, actual);
            if (ok)
                pass3++;
            String output = nums.length <= 3 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), factorial(nums.length), actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_46_Permutations.Solution4.permute\n");
        int pass4 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] nums = tests[i];
            Solution4 solver = outer.new Solution4();
            List<List<Integer>> actual = solver.permute(nums);

            boolean ok = isValid(nums, actual);
            if (ok)
                pass4++;
            String output = nums.length <= 3 ? ", output=" + actual : "";
            System.out.printf("Test %d: nums=%s => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, Arrays.toString(nums), factorial(nums.length), actual.size(), output,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution.permute: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("Solution2.permute: %d/%d tests passed\n", pass2, tests.length);
        System.out.printf("Solution3.permute: %d/%d tests passed\n", pass3, tests.length);
        System.out.printf("Solution4.permute: %d/%d tests passed\n", pass4, tests.length);
    }
}
