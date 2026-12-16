import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class P_207_CourseSchedule {
    /*
    TODO: analysis

    Time: O(nodes + edges) => O(n + m), where n is equal to numCourses and m is the 
    length of the prerequisites 2D array, which represents each edge in the graph

    Space: O(n + m)
    - O(n + m) for the adjacency list
    - O(n) for the indegrees array
    - O(n) for the queue
    */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegrees = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            int[] prereq = prerequisites[i];
            graph.get(prereq[1]).add(prereq[0]);
            indegrees[prereq[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        int processed = 0;

        for (int i = 0; i < indegrees.length; i++) {
            if (indegrees[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int course = queue.poll();
                processed++;

                for (int c : graph.get(course)) {
                    indegrees[c]--;
                    if (indegrees[c] == 0) {
                        queue.offer(c);
                    }
                }
            }
        }

        return processed == numCourses;
    }

    public static void main(String[] args) {
        P_207_CourseSchedule solver = new P_207_CourseSchedule();

        int[][] longChain = new int[1999][];
        for (int i = 0; i < longChain.length; i++) {
            longChain[i] = new int[] { i + 1, i };
        }

        // Each test: {numCourses, prerequisites, expected, description}
        Object[][] tests = {
            { 2, new int[][] { { 1, 0 } }, true, "Example 1: simple dependency" },
            { 2, new int[][] { { 1, 0 }, { 0, 1 } }, false, "Example 2: 2-node cycle" },
            { 1, new int[][] {}, true, "Single course, no prerequisites" },
            { 3, new int[][] {}, true, "No prerequisites at all" },
            { 1, new int[][] { { 0, 0 } }, false, "Self-loop: course requires itself" },
            { 4, new int[][] { { 1, 0 }, { 2, 0 }, { 3, 1 }, { 3, 2 } }, true,
                    "Diamond: course 3 reached twice, but no cycle" },
            { 3, new int[][] { { 1, 0 }, { 0, 1 } }, false,
                    "Hidden cycle: course 2 is free, but 0 <-> 1 is stuck" },
            { 3, new int[][] { { 1, 0 }, { 2, 1 }, { 0, 2 } }, false, "3-node cycle, no free starting course" },
            { 5, new int[][] { { 1, 0 }, { 2, 1 }, { 3, 2 }, { 4, 3 } }, true, "Linear chain" },
            { 6, new int[][] { { 1, 0 }, { 2, 1 }, { 4, 3 }, { 5, 4 }, { 3, 5 } }, false,
                    "Two components: one valid chain, one cycle" },
            { 5, new int[][] { { 1, 0 }, { 2, 1 }, { 3, 2 }, { 1, 3 }, { 4, 0 } }, false,
                    "Cycle downstream of a valid start" },
            { 2000, longChain, true, "Large: 2000-course chain" },
        };

        System.out.println("Running tests for P_207_CourseSchedule.canFinish\n");
        int pass = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean expected = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            boolean actual = solver.canFinish(numCourses, prereqs);
            boolean ok = expected == actual;
            if (ok)
                pass++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%b, actual=%b => %s%n",
                    i + 1, desc, numCourses, prereqStr, expected, actual, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:%n");
        System.out.printf("canFinish: %d/%d tests passed%n", pass, tests.length);
    }
}
