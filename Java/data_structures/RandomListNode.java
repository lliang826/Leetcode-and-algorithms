package data_structures;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

// Linked list node with an extra random pointer (LeetCode's "Node" in problem 138)
public class RandomListNode {
    public int val;
    public RandomListNode next;
    public RandomListNode random;

    public RandomListNode(int val) {
        this.val = val;
    }

    // Builds a list from LeetCode's format: each entry is {val, randomIndex}, randomIndex may be null
    public static RandomListNode createList(Integer[][] pairs) {
        if (pairs == null || pairs.length == 0) {
            return null;
        }
        RandomListNode[] nodes = new RandomListNode[pairs.length];
        for (int i = 0; i < pairs.length; i++) {
            nodes[i] = new RandomListNode(pairs[i][0]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        for (int i = 0; i < pairs.length; i++) {
            if (pairs[i][1] != null) {
                nodes[i].random = nodes[pairs[i][1]];
            }
        }
        return nodes[0];
    }

    // Converts a list back to LeetCode's format; randomIndex is -1 if random points outside the list
    public static Integer[][] listToArray(RandomListNode head) {
        List<RandomListNode> nodes = new ArrayList<>();
        Map<RandomListNode, Integer> indexOf = new IdentityHashMap<>();
        for (RandomListNode curr = head; curr != null; curr = curr.next) {
            indexOf.put(curr, nodes.size());
            nodes.add(curr);
        }
        Integer[][] result = new Integer[nodes.size()][2];
        for (int i = 0; i < nodes.size(); i++) {
            RandomListNode node = nodes.get(i);
            result[i][0] = node.val;
            result[i][1] = node.random == null ? null : indexOf.getOrDefault(node.random, -1);
        }
        return result;
    }

    public static String toString(Integer[][] pairs) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < pairs.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("[").append(pairs[i][0]).append(",").append(pairs[i][1]).append("]");
        }
        return sb.append("]").toString();
    }
}
