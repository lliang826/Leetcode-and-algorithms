import data_structures.ListNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P_143_ReorderList {
    /*


    Time:
    Space:
    */
    public void reorderList(ListNode head) {
        Map<Integer, ListNode> map = new HashMap<>();
        int size = 0;

        ListNode curr = head;
        while (curr != null) {
            map.put(size, curr);
            curr = curr.next;
            size++;
        }

        curr = new ListNode();
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            curr.next = map.get(left);
            curr = curr.next;
            if (left != right) {
                curr.next = map.get(right);
                curr = curr.next;
            }
            left++;
            right--;
        }

        curr.next = null;
    }

    /*


    Time:
    Space:
    */
    public void v2(ListNode head) {
        List<ListNode> list = new ArrayList<>();
        int size = 0;

        ListNode curr = head;
        while (curr != null) {
            list.add(curr);
            curr = curr.next;
            size++;
        }

        ListNode dummy = new ListNode();
        curr = dummy;

        int left = 0;
        int right = size - 1;
        while (left <= right) {
            curr.next = list.get(left);
            curr = curr.next;
            if (left != right) {
                curr.next = list.get(right);
                curr = curr.next;
            }
            left++;
            right--;
        }

        curr.next = null;
    }

    /*


    Time:
    Space:
    */
    public void v3(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode mid = slow;
        ListNode curr = mid.next;
        ListNode prev = null;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        mid.next = null;

        curr = new ListNode();
        while (head != null && prev != null) {
            ListNode headNext = head.next;
            ListNode prevNext = prev.next;

            curr.next = head;
            curr = curr.next;
            curr.next = prev;
            curr = curr.next;

            head = headNext;
            prev = prevNext;
        }

        if (head != null) {
            curr.next = head;
        }
    }

    public static void main(String[] args) {
        P_143_ReorderList solver = new P_143_ReorderList();

        // Test cases: {input array, expected output array}
        // The problem guarantees at least one node, so an empty list is not tested
        Object[][] tests = new Object[][] {
                { new int[] { 1, 2, 3, 4 }, new int[] { 1, 4, 2, 3 } },
                { new int[] { 1, 2, 3, 4, 5 }, new int[] { 1, 5, 2, 4, 3 } },
                // Single node: it is its own partner
                { new int[] { 1 }, new int[] { 1 } },
                // Smallest even length: order is unchanged
                { new int[] { 1, 2 }, new int[] { 1, 2 } },
                // Smallest odd length with a separate middle node
                { new int[] { 1, 2, 3 }, new int[] { 1, 3, 2 } },
                { new int[] { 1, 2, 3, 4, 5, 6 }, new int[] { 1, 6, 2, 5, 3, 4 } },
                { new int[] { 1, 2, 3, 4, 5, 6, 7 }, new int[] { 1, 7, 2, 6, 3, 5, 4 } },
                // Duplicates: nodes must be tracked by position, not by value
                { new int[] { 7, 7, 3, 7 }, new int[] { 7, 7, 7, 3 } }
        };

        System.out.println("Running tests for P_143_ReorderList.reorderList\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] input = (int[]) tests[i][0];
            int[] expected = (int[]) tests[i][1];
            ListNode head = ListNode.createList(input);
            solver.reorderList(head);
            int[] actual = ListNode.listToArray(head);

            boolean ok = java.util.Arrays.equals(expected, actual);
            if (ok)
                pass1++;
            System.out.printf("Test %d: input=%s => expected=%s, actual=%s => %s\n",
                    i + 1, java.util.Arrays.toString(input), java.util.Arrays.toString(expected),
                    java.util.Arrays.toString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_143_ReorderList.v2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] input = (int[]) tests[i][0];
            int[] expected = (int[]) tests[i][1];
            ListNode head = ListNode.createList(input);
            solver.v2(head);
            int[] actual = ListNode.listToArray(head);

            boolean ok = java.util.Arrays.equals(expected, actual);
            if (ok)
                pass2++;
            System.out.printf("Test %d: input=%s => expected=%s, actual=%s => %s\n",
                    i + 1, java.util.Arrays.toString(input), java.util.Arrays.toString(expected),
                    java.util.Arrays.toString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_143_ReorderList.v3\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[] input = (int[]) tests[i][0];
            int[] expected = (int[]) tests[i][1];
            ListNode head = ListNode.createList(input);
            solver.v3(head);
            int[] actual = ListNode.listToArray(head);

            boolean ok = java.util.Arrays.equals(expected, actual);
            if (ok)
                pass3++;
            System.out.printf("Test %d: input=%s => expected=%s, actual=%s => %s\n",
                    i + 1, java.util.Arrays.toString(input), java.util.Arrays.toString(expected),
                    java.util.Arrays.toString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("reorderList: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("v2: %d/%d tests passed\n", pass2, tests.length);
        System.out.printf("v3: %d/%d tests passed\n", pass3, tests.length);
    }
}
