import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class P_210_CourseScheduleII {
    /*
    TODO: analysis (BFS / Kahn's with HashMaps)
    */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegrees = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
            indegrees.put(i, 0);
        }

        for (int i = 0; i < prerequisites.length; i++) {
            graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegrees.put(prerequisites[i][0], indegrees.get(prerequisites[i][0]) + 1);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        int[] res = new int[numCourses];
        int index = 0;

        for (Map.Entry<Integer, Integer> entry : indegrees.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int course = queue.poll();
                res[index] = course;
                index++;

                for (int c : graph.get(course)) {
                    indegrees.put(c, indegrees.get(c) - 1);
                    if (indegrees.get(c) == 0) {
                        queue.offer(c);
                    }
                }
            }
        }

        return index == numCourses ? res : new int[0];
    }

    /*
    TODO: analysis (BFS / Kahn's with frequency arrays)
    */
    public int[] findOrderArray(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegrees = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            indegrees[p[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        int[] res = new int[numCourses];
        int index = 0;

        for (int i = 0; i < indegrees.length; i++) {
            if (indegrees[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int course = queue.poll();
                res[index] = course;
                index++;

                for (int c : graph.get(course)) {
                    indegrees[c]--;
                    if (indegrees[c] == 0) {
                        queue.offer(c);
                    }
                }
            }
        }

        return index == numCourses ? res : new int[0];
    }

    /*
    TODO: analysis (DFS with maps and sets)
    */
    class Solution {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Set<Integer> visiting = new HashSet<>();
        int[] res;
        int index = 0;

        public int[] findOrder(int numCourses, int[][] prerequisites) {
            res = new int[numCourses];
            index = numCourses - 1;

            for (int i = 0; i < numCourses; i++) {
                graph.put(i, new ArrayList<>());
            }

            for (int i = 0; i < prerequisites.length; i++) {
                graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
            }

            for (int i = 0; i < numCourses; i++) {
                if (!dfs(i)) {
                    return new int[0];
                }
            }

            return res;
        }

        private boolean dfs(int course) {
            if (visiting.contains(course)) {
                return false;
            }
            if (!graph.containsKey(course)) {
                return true;
            }

            visiting.add(course);
            for (int c : graph.get(course)) {
                if (!dfs(c)) {
                    return false;
                }
            }
            visiting.remove(course);
            graph.remove(course);
            res[index] = course;
            index--;
            return true;
        }
    }

    /*
    TODO: analysis (DFS with frequency arrays)
    */
    class Solution2 {
        List<List<Integer>> graph = new ArrayList<>();
        boolean[] visiting;
        int[] res;
        int index = 0;

        public int[] findOrder(int numCourses, int[][] prerequisites) {
            visiting = new boolean[numCourses];
            res = new int[numCourses];
            index = numCourses - 1;

            for (int i = 0; i < numCourses; i++) {
                graph.add(i, new ArrayList<>());
            }

            for (int i = 0; i < prerequisites.length; i++) {
                graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
            }

            for (int i = 0; i < numCourses; i++) {
                if (!dfs(i)) {
                    return new int[0];
                }
            }

            return res;
        }

        private boolean dfs(int course) {
            if (visiting[course]) {
                return false;
            }
            if (graph.get(course) == null) {
                return true;
            }

            visiting[course] = true;
            for (int c : graph.get(course)) {
                if (!dfs(c)) {
                    return false;
                }
            }
            visiting[course] = false;
            graph.set(course, null);
            res[index] = course;
            index--;
            return true;
        }
    }

    // Many orders can be correct, so check the properties instead of comparing to one fixed answer:
    // if possible, every course appears exactly once and each prerequisite comes before its course;
    // if impossible (cycle), the result must be an empty array.
    private static boolean isValidOrder(int numCourses, int[][] prerequisites, int[] order, boolean possible) {
        if (!possible) {
            return order.length == 0;
        }
        if (order.length != numCourses) {
            return false;
        }

        int[] position = new int[numCourses];
        Arrays.fill(position, -1);
        for (int i = 0; i < order.length; i++) {
            int course = order[i];
            if (course < 0 || course >= numCourses || position[course] != -1) {
                return false;
            }
            position[course] = i;
        }

        for (int[] prereq : prerequisites) {
            if (position[prereq[1]] > position[prereq[0]]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        P_210_CourseScheduleII solver = new P_210_CourseScheduleII();

        int[][] longChain = new int[1999][];
        for (int i = 0; i < longChain.length; i++) {
            longChain[i] = new int[] { i + 1, i };
        }

        // Course numbers run against the dependency order, so an unsorted/numeric order would be wrong
        int[][] reverseChain = new int[1999][];
        for (int i = 0; i < reverseChain.length; i++) {
            reverseChain[i] = new int[] { i, i + 1 };
        }

        // Each course unlocks the next two, so many paths overlap
        List<int[]> ladderEdges = new ArrayList<>();
        for (int i = 0; i + 1 < 2000; i++) {
            ladderEdges.add(new int[] { i + 1, i });
            if (i + 2 < 2000) {
                ladderEdges.add(new int[] { i + 2, i });
            }
        }
        int[][] ladder = ladderEdges.toArray(new int[0][]);

        // Each test: {numCourses, prerequisites, possible, description}
        Object[][] tests = {
            { 2, new int[][] { { 1, 0 } }, true, "Example 1: simple dependency, only [0,1]" },
            { 4, new int[][] { { 1, 0 }, { 2, 0 }, { 3, 1 }, { 3, 2 } }, true,
                    "Example 2: diamond, [0,1,2,3] or [0,2,1,3]" },
            { 1, new int[][] {}, true, "Example 3: single course, no prerequisites" },
            { 3, new int[][] {}, true, "No prerequisites at all: any order works" },
            { 2, new int[][] { { 1, 0 }, { 0, 1 } }, false, "2-node cycle: return []" },
            { 1, new int[][] { { 0, 0 } }, false, "Self-loop: course requires itself" },
            { 3, new int[][] { { 1, 0 }, { 0, 1 } }, false,
                    "Hidden cycle: course 2 is free, but 0 <-> 1 is stuck, so no full order" },
            { 3, new int[][] { { 1, 0 }, { 2, 1 }, { 0, 2 } }, false, "3-node cycle, no free starting course" },
            { 3, new int[][] { { 0, 1 }, { 1, 2 } }, true,
                    "Reverse numbering: must return [2,1,0], not [0,1,2]" },
            { 6, new int[][] { { 1, 0 }, { 2, 1 }, { 4, 3 }, { 5, 4 }, { 3, 5 } }, false,
                    "Two components: one valid chain, one cycle" },
            { 5, new int[][] { { 1, 0 }, { 2, 1 }, { 3, 2 }, { 1, 3 }, { 4, 0 } }, false,
                    "Cycle downstream of a valid start" },
            { 3, new int[][] { { 1, 0 }, { 1, 0 } }, true,
                    "Duplicate prerequisite: course 1 must not be added twice" },
            { 2000, longChain, true, "Large: 2000-course chain" },
            { 2000, reverseChain, true, "Large: 2000-course chain numbered in reverse" },
            { 2000, ladder, true, "Large: 2000-course ladder (many overlapping paths)" },
        };

        System.out.println("Running tests for P_210_CourseScheduleII.findOrder\n");
        int pass = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean possible = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            int[] actual = solver.findOrder(numCourses, prereqs);
            boolean ok = isValidOrder(numCourses, prereqs, actual, possible);
            if (ok)
                pass++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            String actualStr = actual.length > 10 ? "[" + actual.length + " courses]" : Arrays.toString(actual);
            String expectedStr = possible ? "a valid order" : "[]";
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%s, actual=%s => %s%n",
                    i + 1, desc, numCourses, prereqStr, expectedStr, actualStr, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_210_CourseScheduleII.findOrderArray\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean possible = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            int[] actual = solver.findOrderArray(numCourses, prereqs);
            boolean ok = isValidOrder(numCourses, prereqs, actual, possible);
            if (ok)
                pass2++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            String actualStr = actual.length > 10 ? "[" + actual.length + " courses]" : Arrays.toString(actual);
            String expectedStr = possible ? "a valid order" : "[]";
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%s, actual=%s => %s%n",
                    i + 1, desc, numCourses, prereqStr, expectedStr, actualStr, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_210_CourseScheduleII.Solution.findOrder (DFS)\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean possible = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            // Fresh instance per test, like LeetCode, since Solution keeps state in fields
            Solution dfsSolver = solver.new Solution();
            int[] actual = dfsSolver.findOrder(numCourses, prereqs);
            boolean ok = isValidOrder(numCourses, prereqs, actual, possible);
            if (ok)
                pass3++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            String actualStr = actual.length > 10 ? "[" + actual.length + " courses]" : Arrays.toString(actual);
            String expectedStr = possible ? "a valid order" : "[]";
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%s, actual=%s => %s%n",
                    i + 1, desc, numCourses, prereqStr, expectedStr, actualStr, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_210_CourseScheduleII.Solution2.findOrder (DFS, null marker)\n");
        int pass4 = 0;
        for (int i = 0; i < tests.length; i++) {
            int numCourses = (int) tests[i][0];
            int[][] prereqs = (int[][]) tests[i][1];
            boolean possible = (boolean) tests[i][2];
            String desc = (String) tests[i][3];

            // Fresh instance per test, like LeetCode, since Solution2 keeps state in fields
            Solution2 dfsSolver2 = solver.new Solution2();
            int[] actual = dfsSolver2.findOrder(numCourses, prereqs);
            boolean ok = isValidOrder(numCourses, prereqs, actual, possible);
            if (ok)
                pass4++;

            String prereqStr = prereqs.length > 10 ? "[" + prereqs.length + " edges]" : Arrays.deepToString(prereqs);
            String actualStr = actual.length > 10 ? "[" + actual.length + " courses]" : Arrays.toString(actual);
            String expectedStr = possible ? "a valid order" : "[]";
            System.out.printf("Test %d (%s): numCourses=%d, prerequisites=%s => expected=%s, actual=%s => %s%n",
                    i + 1, desc, numCourses, prereqStr, expectedStr, actualStr, ok ? "PASS" : "FAIL");
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:%n");
        System.out.printf("findOrder (BFS / Kahn's, HashMaps): %d/%d tests passed%n", pass, tests.length);
        System.out.printf("findOrderArray (BFS / Kahn's, indegree array): %d/%d tests passed%n", pass2, tests.length);
        System.out.printf("Solution.findOrder (DFS): %d/%d tests passed%n", pass3, tests.length);
        System.out.printf("Solution2.findOrder (DFS, null marker): %d/%d tests passed%n", pass4, tests.length);
    }
}
