import java.util.Stack;

public class P_150_EvaluateReversePolishNotation {
    /*
    Stack approach. In Reverse Polish Notation, an operator always applies to the two most recent values, so a
    stack (last in, first out) is a natural fit.
    If the token is a number, push it onto the stack. Otherwise it is an operator, so pop two values, perform the
    arithmetic, and push the result back onto the stack. The last value left on the stack is the answer.
    Order matters for subtraction and division: the first value popped is the right operand (b), and the second
    value popped is the left operand (a).
    Integer division in Java already truncates toward zero, which is what the problem asks for.

    Time: O(n), where n is the number of tokens
      - each token is processed once, and each push/pop is O(1)
    Space: O(n) because of the stack
      - in the worst case scenario, all of the numbers come before the operators
    */
    class Solution {
        public int evalRPN(String[] tokens) {
            Stack<String> stack = new Stack<>();
            for (String s : tokens) {
                if (canParseStringToInt(s)) {
                    stack.push(s);
                } else {
                    int b = Integer.parseInt(stack.pop());
                    int a = Integer.parseInt(stack.pop());
                    int res = performArithmetic(a, b, s);
                    stack.push(Integer.toString(res));
                }
            }

            return Integer.parseInt(stack.peek());
        }

        private boolean canParseStringToInt(String s) {
            try {
                Integer.parseInt(s);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }

        private int performArithmetic(int a, int b, String operation) {
            switch (operation) {
                case "+":
                    return a + b;
                case "-":
                    return a - b;
                case "*":
                    return a * b;
                case "/":
                    return a / b;
                default:
                    return Integer.MIN_VALUE;
            }
        }
    }

    public static void main(String[] args) {
        P_150_EvaluateReversePolishNotation outer = new P_150_EvaluateReversePolishNotation();

        // Test cases: {tokens, expected}
        Object[][] tests = new Object[][] {
                // LeetCode examples
                { new String[] { "2", "1", "+", "3", "*" }, 9 },
                { new String[] { "4", "13", "5", "/", "+" }, 6 },
                { new String[] { "10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+" }, 22 },
                // Single token, no operators
                { new String[] { "18" }, 18 },
                // Negative number must not be mistaken for the "-" operator
                { new String[] { "-7" }, -7 },
                { new String[] { "-3", "-4", "*" }, 12 },
                // Operand order matters for subtraction and division
                { new String[] { "3", "5", "-" }, -2 },
                { new String[] { "2", "10", "/" }, 0 },
                // Division truncates toward zero, not down
                { new String[] { "-7", "2", "/" }, -3 },
                { new String[] { "7", "-2", "/" }, -3 },
                // Zero as the dividend
                { new String[] { "0", "5", "/" }, 0 },
                // All numbers first, so the stack reaches its deepest point
                { new String[] { "1", "2", "3", "4", "+", "+", "+" }, 10 },
                { new String[] { "2", "3", "4", "*", "-" }, -10 },
                // Operators interleaved with numbers
                { new String[] { "5", "1", "2", "+", "4", "*", "+", "3", "-" }, 14 },
                // Intermediate result goes beyond the token range of [-200, 200]
                { new String[] { "-200", "200", "*" }, -40000 }
        };

        System.out.println("Running tests for P_150_EvaluateReversePolishNotation.Solution.evalRPN\n");
        int passed = 0;
        for (int i = 0; i < tests.length; i++) {
            String[] tokens = (String[]) tests[i][0];
            int expected = (int) tests[i][1];

            Solution solver = outer.new Solution();
            int actual = solver.evalRPN(tokens);

            boolean ok = expected == actual;
            if (ok)
                passed++;
            System.out.printf("Test %d: tokens=[%s] => expected=%d, actual=%d => %s\n",
                    i + 1, String.join(", ", tokens), expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("evalRPN: %d/%d tests passed\n", passed, tests.length);
    }
}
