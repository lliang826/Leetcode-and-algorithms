import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class P_22_GenerateParentheses {
    /*
    Number of closing parentheses must be <= open parentheses

    Time:
    Space:
    */
    class Solution {
        public List<String> generateParenthesis(int n) {
            List<String> res = new ArrayList<>();
            backtrack(new StringBuilder(), res, n, 0, 0);
            return res;
        }

        private void backtrack(StringBuilder sb, List<String> res, int n, int open, int close) {
            if (open == n && close == n) {
                res.add(sb.toString());
                return;
            }

            if (open < n) {
                sb.append("(");
                backtrack(sb, res, n, open + 1, close);
                sb.deleteCharAt(sb.length() - 1);
            }

            if (close < open) {
                sb.append(")");
                backtrack(sb, res, n, open, close + 1);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }

    // The number of valid combinations for n pairs is the nth Catalan number
    private static long catalan(int n) {
        long c = 1;
        for (int i = 0; i < n; i++) {
            c = c * 2 * (2 * i + 1) / (i + 2);
        }
        return c;
    }

    private static boolean isBalanced(String s) {
        int balance = 0;
        for (char ch : s.toCharArray()) {
            balance += (ch == '(') ? 1 : -1;
            if (balance < 0)
                return false;
        }
        return balance == 0;
    }

    // Correct iff every string is balanced with length 2n, there are no duplicates,
    // and the count equals Catalan(n) (so no valid combination is missing)
    private static boolean isValid(int n, List<String> actual) {
        if (actual.size() != catalan(n))
            return false;
        Set<String> seen = new HashSet<>();
        for (String s : actual) {
            if (s.length() != 2 * n || !isBalanced(s) || !seen.add(s))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        P_22_GenerateParentheses outer = new P_22_GenerateParentheses();

        // Constraints: 1 <= n <= 8
        int[] tests = { 1, 2, 3, 4, 5, 6, 7, 8 };

        System.out.println("Running tests for P_22_GenerateParentheses.Solution.generateParenthesis\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            int n = tests[i];
            Solution solver = outer.new Solution();
            List<String> actual = solver.generateParenthesis(n);

            boolean ok = isValid(n, actual);
            if (ok)
                pass1++;
            String output = n <= 3 ? ", output=" + actual : "";
            System.out.printf("Test %d: n=%d => expected count=%d, actual count=%d%s => %s\n",
                    i + 1, n, catalan(n), actual.size(), output, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution.generateParenthesis: %d/%d tests passed\n", pass1, tests.length);
    }
}
