import data_structures.RandomListNode;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

public class P_138_CopyListWithRandomPointer {
    /*
    Time: O(n), where n is the number of nodes
    Space: O(n), for the hash map from original nodes to copies
    */
    public RandomListNode copyRandomList(RandomListNode head) {
        if (head == null) {
            return null;
        }

        Map<RandomListNode, RandomListNode> map = new HashMap<>();
        RandomListNode originalHead = head;

        while (head != null) {
            RandomListNode node = new RandomListNode(head.val);
            map.put(head, node);
            head = head.next;
        }

        head = originalHead;
        while (head != null) {
            RandomListNode curr = map.get(head);
            curr.next = map.get(head.next);
            curr.random = map.get(head.random);
            head = head.next;
        }

        return map.get(originalHead);
    }

    // Returns true if any node in the copy is a node from the original list (i.e. not a deep copy)
    private static boolean sharesNodes(RandomListNode original, RandomListNode copy) {
        Set<RandomListNode> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        for (RandomListNode curr = original; curr != null; curr = curr.next) {
            originals.add(curr);
        }
        for (RandomListNode curr = copy; curr != null; curr = curr.next) {
            if (originals.contains(curr) || (curr.random != null && originals.contains(curr.random))) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        P_138_CopyListWithRandomPointer solver = new P_138_CopyListWithRandomPointer();

        // Each list is in LeetCode format: {val, randomIndex}, randomIndex null means random = null
        Integer[][][] tests = new Integer[][][] {
                { { 7, null }, { 13, 0 }, { 11, 4 }, { 10, 2 }, { 1, 0 } },
                { { 1, 1 }, { 2, 1 } },
                { { 3, null }, { 3, 0 }, { 3, null } },
                {},
                { { 1, null } },
                { { 1, 0 } },
                { { 1, 1 }, { 2, 0 } },
                { { 5, 2 }, { 5, 0 }, { 5, 1 } },
                { { 1, 3 }, { 2, 3 }, { 3, 3 }, { 4, 3 } },
                { { 1, null }, { 2, null }, { 3, null }, { 4, null } }
        };

        System.out.println("Running tests for P_138_CopyListWithRandomPointer.copyRandomList\n");
        int pass = 0;
        for (int i = 0; i < tests.length; i++) {
            Integer[][] input = tests[i];
            RandomListNode original = RandomListNode.createList(input);
            RandomListNode copy = solver.copyRandomList(original);

            Integer[][] actual = RandomListNode.listToArray(copy);
            boolean sameStructure = Arrays.deepEquals(input, actual);
            boolean deepCopy = !sharesNodes(original, copy);
            boolean originalIntact = Arrays.deepEquals(input, RandomListNode.listToArray(original));
            boolean ok = sameStructure && deepCopy && originalIntact;
            if (ok)
                pass++;
            System.out.printf("Test %d: input=%s => actual=%s, deepCopy=%b, originalIntact=%b => %s\n",
                    i + 1, RandomListNode.toString(input), RandomListNode.toString(actual),
                    deepCopy, originalIntact, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("copyRandomList: %d/%d tests passed\n", pass, tests.length);
    }
}
