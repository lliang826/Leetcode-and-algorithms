import data_structures.ListNode;
import java.util.Arrays;

public class P_2_AddTwoNumbers {
    /*
    Iterate through both lists and create a new linked list for the result (use a dummy node to
    point to the start of the results list). 
    Edge cases:
    - If one of the lists is longer than the other, the additional nodes need to be added to 
    the results list
    - If there's a carryover 1 after adding the last nodes/digits, it needs to be added to the
    results list too
    
    Time: O(n + m), where n is the # of nodes in l1 and m is the # nodes in l2
    
    Space: O(max(n, m)), the results list will be of length n or m, depending on which one is
    longer
    */
    class Solution {
        ListNode res = new ListNode();
        ListNode curr = res;
        int carryOver = 0;

        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            while (l1 != null && l2 != null) {
                add(l1.val, l2.val);
                l1 = l1.next;
                l2 = l2.next;
            }

            while (l1 != null) {
                add(l1.val, 0);
                l1 = l1.next;
            }

            while (l2 != null) {
                add(0, l2.val);
                l2 = l2.next;
            }

            if (carryOver == 1) {
                add(0, 0);
            }

            return res.next;
        }

        private void add(int val1, int val2) {
            int sum = val1 + val2 + carryOver;
            int remainder = sum % 10;
            carryOver = sum / 10;

            ListNode node = new ListNode(remainder);
            curr.next = node;
            curr = node;
        }
    }

    public static void main(String[] args) {
        P_2_AddTwoNumbers outer = new P_2_AddTwoNumbers();

        // Test cases: {l1, l2, expected}
        int[][][] tests = new int[][][] {
                { { 2, 4, 3 }, { 5, 6, 4 }, { 7, 0, 8 } },
                { { 0 }, { 0 }, { 0 } },
                { { 9, 9, 9, 9, 9, 9, 9 }, { 9, 9, 9, 9 }, { 8, 9, 9, 9, 0, 0, 0, 1 } },
                { { 5 }, { 5 }, { 0, 1 } },
                { { 1 }, { 9, 9, 9 }, { 0, 0, 0, 1 } },
                { { 9, 9, 9 }, { 1 }, { 0, 0, 0, 1 } },
                { { 1, 8 }, { 0 }, { 1, 8 } },
                { { 2, 4 }, { 5, 6, 4 }, { 7, 0, 5 } },
                { { 1, 2, 3 }, { 4, 5, 6 }, { 5, 7, 9 } },
                { { 9 }, { 9 }, { 8, 1 } }
        };

        System.out.println("Running tests for P_2_AddTwoNumbers.addTwoNumbers\n");
        int passed = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] input1 = tests[i][0];
            int[] input2 = tests[i][1];
            int[] expected = tests[i][2];

            // Fresh instance per test because Solution keeps state in instance fields
            Solution solver = outer.new Solution();
            ListNode result = solver.addTwoNumbers(ListNode.createList(input1), ListNode.createList(input2));
            int[] actual = ListNode.listToArray(result);

            boolean ok = Arrays.equals(expected, actual);
            if (ok)
                passed++;
            System.out.printf("Test %d: l1=%s, l2=%s => expected=%s, actual=%s => %s\n",
                    i + 1, Arrays.toString(input1), Arrays.toString(input2), Arrays.toString(expected),
                    Arrays.toString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("addTwoNumbers: %d/%d tests passed\n", passed, tests.length);
    }
}
