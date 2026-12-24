import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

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

    public boolean canFinishHashMap(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        Map<Integer, Integer> indegrees = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            map.put(i, new ArrayList<>());
            indegrees.put(i, 0);
        }

        for (int i = 0; i < prerequisites.length; i++) {
            map.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegrees.put(prerequisites[i][0], indegrees.getOrDefault(prerequisites[i][0], 0) + 1);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> processed = new HashSet<>();

        for (Map.Entry<Integer, Integer> entry : indegrees.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
                processed.add(entry.getKey());
            }
        }

        while (!queue.isEmpty()) {
            int course = queue.poll();

            for (int c : map.get(course)) {
                indegrees.put(c, indegrees.get(c) - 1);
                if (indegrees.get(c) == 0) {
                    queue.offer(c);
                    processed.add(c);
                }
            }
        }

        return processed.size() == numCourses;
    }
    
    class Solution {
        List<List<Integer>> list;
        Set<Integer> visiting;

        public boolean canFinish(int numCourses, int[][] prerequisites) {
            list = new ArrayList<>();
            visiting = new HashSet<>();

            for (int i = 0; i < numCourses; i++) {
                list.add(new ArrayList<>());
            }

            for (int i = 0; i < prerequisites.length; i++) {
                int[] prereq = prerequisites[i];
                list.get(prereq[1]).add(prereq[0]);
            }

            for (int i = 0; i < numCourses; i++) {
                if (!dfs(i)) {
                    return false;
                }
            }

            return true;
        }

        private boolean dfs(int index) {
            if (visiting.contains(index)) {
                return false;
            }
            if (list.get(index).isEmpty()) {
                return true;
            }

            visiting.add(index);
            for (int i : list.get(index)) {
                if (!dfs(i)) {
                    return false;
                }
            }
            visiting.remove(index);
            list.set(index, new ArrayList<>());
            return true;
        }
    }

    public static void main(String[] args) {
        P_207_CourseSchedule solver = new P_207_CourseSchedule();

        int[][] longChain = new int[1999][];
        for (int i = 0; i < longChain.length; i++) {
            longChain[i] = new int[] { i + 1, i };
        }

        // Each course unlocks the next two, so DFS without memoization re-explores exponentially many paths
        List<int[]> ladderEdges = new ArrayList<>();
        for (int i = 0; i + 1 < 2000; i++) {
            ladderEdges.add(new int[] { i + 1, i });
            if (i + 2 < 2000) {
                ladderEdges.add(new int[] { i + 2, i });
            }
        }
        int[][] ladder = ladderEdges.toArray(new int[0][]);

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
            { 3, new int[][] { { 1, 0 }, { 1, 0 } }, true,
                    "Duplicate prerequisite: indegree counts the same edge twice" },
            { 2000, longChain, true, "Large: 2000-course chain" },
            { 2000, ladder, true, "Large: 2000-course ladder (many overlapping paths)" },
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

        System.out.println("\nRunning tests for P_207_CourseSchedule.canFinishHashMap\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean expected = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            boolean actual = solver.canFinishHashMap(numCourses, prereqs);
            boolean ok = expected == actual;
            if (ok)
                pass3++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%b, actual=%b => %s%n",
                    i + 1, desc, numCourses, prereqStr, expected, actual, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_207_CourseSchedule.Solution.canFinish (DFS)\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean expected = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            // Fresh instance per test, like LeetCode, since Solution keeps state in fields
            Solution dfsSolver = solver.new Solution();
            boolean actual = dfsSolver.canFinish(numCourses, prereqs);
            boolean ok = expected == actual;
            if (ok)
                pass2++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%b, actual=%b => %s%n",
                    i + 1, desc, numCourses, prereqStr, expected, actual, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:%n");
        System.out.printf("canFinish (BFS / Kahn's): %d/%d tests passed%n", pass, tests.length);
        System.out.printf("canFinishHashMap (BFS / Kahn's, HashMaps): %d/%d tests passed%n", pass3, tests.length);
        System.out.printf("Solution.canFinish (DFS): %d/%d tests passed%n", pass2, tests.length);
    }
}
