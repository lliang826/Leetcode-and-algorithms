import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class P_621_TaskScheduler {
    /*
    HashMap + maxHeap + Queue

    Bit of a tricky problem.
    
    Since tasks can appear more than once, we need a hashmap to count the frequency
    of each letter task. Then, we need to use a greedy approach: We have to do the
    highest frequency task first because there's a cooldown; doing it first allows
    us to do other tasks in between while we wait. Otherwise, the total number of
    intervals could increase, but the problem wants us to find the minimum.

    To find the highest frequency task, we can use a maxHeap. Then, we need a Queue
    to store the tasks that are on cooldown: each Queue item contains the task and
    its last run cycle. The element at the front of the queue is always the next one
    to be re-added to the maxHeap and run again. Each cycle can only process a single
    task, so we know that the element at the front of the queue was processed before
    all the other elements in the queue. 

    Time: O(N + T) => O(T), where N is the number of tasks and T is the number of time steps (the answer)
    - O(N) to iterate through the input char array to count frequencies
    - O(1) to add all distinct characters to the maxHeap: at most 26 offers, each O(log 26)
    - O(T) for the while loop: one iteration per time step, including idle steps; each heap
      poll/offer is O(log 26) = O(1)
    - Since T >= N, O(N + T) => O(T). In the worst case (only one task type), T = (N - 1)(n + 1) + 1,
      so this is O(N * n), where n is the cooldown
    
    Space: O(1 + 1 + 1) => O(1) because the letter tasks are from A to Z, at most 26 distinct elements
    - O(1) for the frequency hashmap
    - O(1) for the maxHeap
    - O(1) for the queue
    */
    class Solution {
        class PreviousTaskCycle {
            char c;
            int cycle;

            public PreviousTaskCycle(char c, int cycle) {
                this.c = c;
                this.cycle = cycle;
            }
        }

        public int leastInterval(char[] tasks, int n) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : tasks) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }

            PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> {
                return map.get(b) - map.get(a);
            });
            for (char key : map.keySet()) {
                maxHeap.offer(key);
            }

            int count = 0;
            Queue<PreviousTaskCycle> queue = new ArrayDeque<>();

            while (!maxHeap.isEmpty() || !queue.isEmpty()) {
                count++;

                if (!maxHeap.isEmpty()) {
                    Character c = maxHeap.poll();
                    int newFreq = map.get(c) - 1;
                    map.put(c, newFreq);

                    if (newFreq != 0) {
                        PreviousTaskCycle p = new PreviousTaskCycle(c, count);
                        queue.offer(p);
                    }
                }
                if (!queue.isEmpty() && queue.peek().cycle + n == count) {
                    PreviousTaskCycle p = queue.poll();
                    maxHeap.offer(p.c);
                }
            }

            return count;
        }
    }

    public static void main(String[] args) {
        P_621_TaskScheduler outer = new P_621_TaskScheduler();

        // Test cases: {tasks, n, expected}
        Object[][] tests = new Object[][] {
                // LeetCode examples
                { "AAABBB", 2, 8 },
                { "ACABDB", 1, 6 },
                { "AAABBB", 3, 10 },
                // Greedy matters: running B/C first would give 9
                { "AAABC", 2, 7 },
                // No cooldown: answer is just the number of tasks
                { "AAABBB", 0, 6 },
                // Single task
                { "A", 5, 1 },
                // Only one task type: idles between every run
                { "AAAA", 3, 13 },
                // One dominant task, others fill the gaps with idles left over
                { "AAAAAABCDEFG", 2, 16 },
                // All distinct: never idle
                { "ABCDEFGHIJ", 2, 10 },
                // Enough variety to fill every gap: no idles even with ties
                { "AAABBBCCCDDE", 2, 12 },
                // Three tasks tie for max frequency
                { "AABBCC", 2, 6 },
                // Ties for max with a larger cooldown
                { "AAABBBCC", 4, 12 }
        };

        System.out.println("Running tests for P_621_TaskScheduler.Solution\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            String tasks = (String) tests[i][0];
            int n = (int) tests[i][1];
            int expected = (int) tests[i][2];
            Solution solver = outer.new Solution();
            int actual = solver.leastInterval(tasks.toCharArray(), n);

            boolean ok = expected == actual;
            if (ok)
                pass1++;
            System.out.printf("Test %d: tasks=%s, n=%d => expected=%d, actual=%d => %s\n",
                    i + 1, java.util.Arrays.toString(tasks.toCharArray()), n, expected, actual,
                    (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution: %d/%d tests passed\n", pass1, tests.length);
    }
}
