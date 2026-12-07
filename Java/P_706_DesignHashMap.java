import java.util.Arrays;

public class P_706_DesignHashMap {
    /*
    Array approach.
    */
    class MyHashMap {
        int[] arr;

        public MyHashMap() {
            arr = new int[1000001];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = -1;
            }
        }

        public void put(int key, int value) {
            arr[key] = value;
        }

        public int get(int key) {
            return arr[key];
        }

        public void remove(int key) {
            arr[key] = -1;
        }
    }

    /*
    LinkedList buckets approach. Can also use a dynamic array (ArrayList) buckets approach.
    Also called chaining approach.
    */
    class ListNode {
        int key;
        int val;
        ListNode next;

        public ListNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    class MyHashMap2 {
        ListNode[] buckets;
        int numBuckets = 10001;

        public MyHashMap2() {
            buckets = new ListNode[numBuckets];
            for (int i = 0; i < buckets.length; i++) {
                buckets[i] = new ListNode(-1, -1);
            }
        }

        public void put(int key, int value) {
            ListNode prev = findPrev(key);
            ListNode curr = prev.next;

            if (curr != null) {
                curr.val = value;
            } else {
                ListNode newPair = new ListNode(key, value);
                prev.next = newPair;
            }
        }

        public int get(int key) {
            ListNode prev = findPrev(key);
            ListNode curr = prev.next;
            return curr == null ? -1 : curr.val;
        }

        public void remove(int key) {
            ListNode prev = findPrev(key);
            ListNode curr = prev.next;

            if (curr != null) {
                prev.next = curr.next;
            }
        }

        private ListNode findPrev(int key) {
            int index = getIndex(key);
            ListNode curr = buckets[index];
            ListNode prev = null;

            while (curr != null && curr.key != key) {
                prev = curr;
                curr = curr.next;
            }

            return prev;
        }

        private int getIndex(int key) {
            return key % numBuckets;
        }
    }

    /**
     * Your MyHashMap object will be instantiated and called as such:
     * MyHashMap obj = new MyHashMap();
     * obj.put(key,value);
     * int param_2 = obj.get(key);
     * obj.remove(key);
     */

    public static void main(String[] args) {
        P_706_DesignHashMap outer = new P_706_DesignHashMap();

        // Keys 5, 10006 and 20007 all land in bucket 5 when there are 10001 buckets (key % 10001 == 5),
        // so they test collisions in MyHashMap2.
        // Test cases: {operations, arguments, expected outputs (null for put/remove), description}
        Object[][] tests = new Object[][] {
                { new String[] { "put", "put", "get", "get", "put", "get", "remove", "get" },
                        new int[][] { { 1, 1 }, { 2, 2 }, { 1 }, { 3 }, { 2, 1 }, { 2 }, { 2 }, { 2 } },
                        new Integer[] { null, null, 1, -1, null, 1, null, -1 },
                        "LC Example 1" },
                { new String[] { "get", "get" },
                        new int[][] { { 0 }, { 1000000 } },
                        new Integer[] { -1, -1 },
                        "Get on empty map returns -1" },
                { new String[] { "put", "put", "get", "get" },
                        new int[][] { { 0, 0 }, { 1000000, 1000000 }, { 0 }, { 1000000 } },
                        new Integer[] { null, null, 0, 1000000 },
                        "Boundary keys/values: value 0 is a real mapping, not 'missing'" },
                { new String[] { "put", "put", "put", "get", "get", "get" },
                        new int[][] { { 5, 1 }, { 10006, 2 }, { 20007, 3 }, { 5 }, { 10006 }, { 20007 } },
                        new Integer[] { null, null, null, 1, 2, 3 },
                        "Colliding keys in the same bucket keep separate values" },
                { new String[] { "put", "put", "put", "remove", "get", "get", "get" },
                        new int[][] { { 5, 1 }, { 10006, 2 }, { 20007, 3 }, { 5 }, { 5 }, { 10006 }, { 20007 } },
                        new Integer[] { null, null, null, null, -1, 2, 3 },
                        "Remove first node in a chain" },
                { new String[] { "put", "put", "put", "remove", "get", "get", "get" },
                        new int[][] { { 5, 1 }, { 10006, 2 }, { 20007, 3 }, { 10006 }, { 5 }, { 10006 }, { 20007 } },
                        new Integer[] { null, null, null, null, 1, -1, 3 },
                        "Remove middle node in a chain" },
                { new String[] { "put", "put", "put", "remove", "get", "get", "get" },
                        new int[][] { { 5, 1 }, { 10006, 2 }, { 20007, 3 }, { 20007 }, { 5 }, { 10006 }, { 20007 } },
                        new Integer[] { null, null, null, null, 1, 2, -1 },
                        "Remove last node in a chain" },
                { new String[] { "put", "put", "put", "put", "get", "get", "get" },
                        new int[][] { { 5, 1 }, { 10006, 2 }, { 20007, 3 }, { 10006, 99 }, { 5 }, { 10006 }, { 20007 } },
                        new Integer[] { null, null, null, null, 1, 99, 3 },
                        "Update a key in the middle of a chain without adding a duplicate" },
                { new String[] { "put", "remove", "remove", "get" },
                        new int[][] { { 1, 1 }, { 2 }, { 10002 }, { 1 } },
                        new Integer[] { null, null, null, 1 },
                        "Removing missing keys (incl. same bucket as key 1) is a no-op" },
                { new String[] { "put", "remove", "remove", "get", "put", "get" },
                        new int[][] { { 1, 1 }, { 1 }, { 1 }, { 1 }, { 1, 5 }, { 1 } },
                        new Integer[] { null, null, null, -1, null, 5 },
                        "Remove twice, then re-insert the same key" }
        };

        System.out.println("Running tests for P_706_DesignHashMap.MyHashMap\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            String[] ops = (String[]) tests[i][0];
            int[][] opArgs = (int[][]) tests[i][1];
            Integer[] expected = (Integer[]) tests[i][2];
            String desc = (String) tests[i][3];

            // Fresh map per test case.
            P_706_DesignHashMap.MyHashMap map = outer.new MyHashMap();
            Integer[] actual = new Integer[ops.length];
            for (int j = 0; j < ops.length; j++) {
                switch (ops[j]) {
                    case "put":
                        map.put(opArgs[j][0], opArgs[j][1]);
                        break;
                    case "get":
                        actual[j] = map.get(opArgs[j][0]);
                        break;
                    case "remove":
                        map.remove(opArgs[j][0]);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operation: " + ops[j]);
                }
            }

            boolean ok = Arrays.equals(expected, actual);
            if (ok)
                pass1++;
            System.out.printf("Test %d (%s):%n  ops=%s%n  args=%s%n  expected=%s%n  actual=  %s%n  => %s%n%n",
                    i + 1, desc, Arrays.toString(ops), Arrays.deepToString(opArgs),
                    Arrays.toString(expected), Arrays.toString(actual), ok ? "PASS" : "FAIL");
        }

        System.out.println("=".repeat(50));

        System.out.println("\nRunning tests for P_706_DesignHashMap.MyHashMap2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            String[] ops = (String[]) tests[i][0];
            int[][] opArgs = (int[][]) tests[i][1];
            Integer[] expected = (Integer[]) tests[i][2];
            String desc = (String) tests[i][3];

            // Fresh map per test case.
            P_706_DesignHashMap.MyHashMap2 map = outer.new MyHashMap2();
            Integer[] actual = new Integer[ops.length];
            for (int j = 0; j < ops.length; j++) {
                switch (ops[j]) {
                    case "put":
                        map.put(opArgs[j][0], opArgs[j][1]);
                        break;
                    case "get":
                        actual[j] = map.get(opArgs[j][0]);
                        break;
                    case "remove":
                        map.remove(opArgs[j][0]);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operation: " + ops[j]);
                }
            }

            boolean ok = Arrays.equals(expected, actual);
            if (ok)
                pass2++;
            System.out.printf("Test %d (%s):%n  ops=%s%n  args=%s%n  expected=%s%n  actual=  %s%n  => %s%n%n",
                    i + 1, desc, Arrays.toString(ops), Arrays.deepToString(opArgs),
                    Arrays.toString(expected), Arrays.toString(actual), ok ? "PASS" : "FAIL");
        }

        System.out.println("=".repeat(50));
        System.out.printf("Overall Summary:%n");
        System.out.printf("MyHashMap: %d/%d tests passed%n", pass1, tests.length);
        System.out.printf("MyHashMap2: %d/%d tests passed%n", pass2, tests.length);
    }
}
