import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P_981_TimeBasedKeyValueStore {
    /*
    Brute force approach.
    
    Time:
    - O(1) amortized for set(), adding a value to the hashmap is O(1), but appending a
    value to the end of the arraylist is O(1) amortized
    - O(n) for get(), where n is the # of calls to set()
    
    Space: O(n)
    - O(n), where n is the # of calls to set()
    */
    class Solution {
        class TimestampValue {
            private int timestamp;
            private String value;

            public TimestampValue(int timestamp, String value) {
                this.timestamp = timestamp;
                this.value = value;
            }

            public int getTimestamp() {
                return timestamp;
            }

            public String getValue() {
                return value;
            }
        }

        class TimeMap {
            private Map<String, List<TimestampValue>> map;

            public TimeMap() {
                map = new HashMap<>();
            }

            public void set(String key, String value, int timestamp) {
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(new TimestampValue(timestamp, value));
            }

            public String get(String key, int timestamp) {
                if (!map.containsKey(key)) {
                    return "";
                }

                List<TimestampValue> list = map.get(key);
                String prev = "";
                for (TimestampValue t : list) {
                    if (t.getTimestamp() <= timestamp) {
                        prev = t.getValue();
                    }
                }
                return prev;
            }
        }
    }

    /*
    Binary search approach. Instead of iterating through all the values for a key to find
    one that fits the timestamp, we can use binary search to improve the performance
    because the problem constraints state that all timestamps are strictly increasing. 
    
    Time:
    - O(1) amortized for set(), adding a value to the hashmap is O(1), but appending a
    value to the end of the arraylist is O(1) amortized
    - O(log n) for get(), where n is the # of calls to set()
    
    Space: O(n)
    - O(n), where n is the # of calls to set()
    */
    class Solution2 {
        class TimestampValue {
            private int timestamp;
            private String value;

            public TimestampValue(int timestamp, String value) {
                this.timestamp = timestamp;
                this.value = value;
            }

            public int getTimestamp() {
                return timestamp;
            }

            public String getValue() {
                return value;
            }
        }

        class TimeMap {
            private Map<String, List<TimestampValue>> map;

            public TimeMap() {
                map = new HashMap<>();
            }

            public void set(String key, String value, int timestamp) {
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(new TimestampValue(timestamp, value));
            }

            public String get(String key, int timestamp) {
                if (!map.containsKey(key)) {
                    return "";
                }

                List<TimestampValue> list = map.get(key);
                int left = 0;
                int right = list.size() - 1;
                String res = "";

                while (left <= right) {
                    int mid = (right - left) / 2 + left;
                    if (list.get(mid).getTimestamp() <= timestamp) {
                        left = mid + 1;
                        res = list.get(mid).getValue();
                    } else {
                        right = mid - 1;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        P_981_TimeBasedKeyValueStore outer = new P_981_TimeBasedKeyValueStore();

        // Each test set runs on a fresh TimeMap:
        // {"set", key, timestamp, value} or {"get", key, timestamp, expected}
        Object[][][] testSets = new Object[][][] {
            // Test 1: Example from LeetCode
            {
                { "set", "foo", 1, "bar" },
                { "get", "foo", 1, "bar" },
                { "get", "foo", 3, "bar" },
                { "set", "foo", 4, "bar2" },
                { "get", "foo", 4, "bar2" },
                { "get", "foo", 5, "bar2" }
            },
            // Test 2: Empty map - the key was never set
            {
                { "get", "foo", 1, "" }
            },
            // Test 3: Every stored timestamp is too late
            {
                { "set", "love", 10, "high" },
                { "set", "love", 20, "low" },
                { "get", "love", 5, "" },
                { "get", "love", 9, "" },
                { "get", "love", 10, "high" }
            },
            // Test 4: Even number of entries - before, exact, between, and after
            {
                { "set", "mood", 1, "happy" },
                { "set", "mood", 3, "sad" },
                { "get", "mood", 0, "" },
                { "get", "mood", 1, "happy" },
                { "get", "mood", 2, "happy" },
                { "get", "mood", 3, "sad" },
                { "get", "mood", 9, "sad" }
            },
            // Test 5: Odd number of entries - every exact match and every gap
            {
                { "set", "k", 1, "a" },
                { "set", "k", 4, "b" },
                { "set", "k", 7, "c" },
                { "set", "k", 10, "d" },
                { "set", "k", 13, "e" },
                { "get", "k", 1, "a" },
                { "get", "k", 3, "a" },
                { "get", "k", 4, "b" },
                { "get", "k", 6, "b" },
                { "get", "k", 7, "c" },
                { "get", "k", 9, "c" },
                { "get", "k", 10, "d" },
                { "get", "k", 12, "d" },
                { "get", "k", 13, "e" },
                { "get", "k", 100, "e" }
            },
            // Test 6: Keys are independent, even with interleaved timestamps
            {
                { "set", "a", 1, "a1" },
                { "set", "b", 2, "b2" },
                { "set", "a", 3, "a3" },
                { "set", "b", 4, "b4" },
                { "get", "a", 2, "a1" },
                { "get", "b", 1, "" },
                { "get", "b", 3, "b2" },
                { "get", "a", 4, "a3" },
                { "get", "c", 4, "" }
            },
            // Test 7: The same value stored again after a different one
            {
                { "set", "light", 1, "on" },
                { "set", "light", 2, "off" },
                { "set", "light", 3, "on" },
                { "get", "light", 1, "on" },
                { "get", "light", 2, "off" },
                { "get", "light", 3, "on" }
            },
            // Test 8: Large gap, up to the maximum timestamp (10^7)
            {
                { "set", "big", 1, "first" },
                { "set", "big", 10000000, "last" },
                { "get", "big", 9999999, "first" },
                { "get", "big", 10000000, "last" }
            }
        };

        System.out.println("Running tests for P_981_TimeBasedKeyValueStore.Solution.TimeMap\n");
        int pass = 0;
        int totalTests = 0;

        for (int i = 0; i < testSets.length; i++) {
            Solution solution = outer.new Solution();
            Solution.TimeMap timeMap = solution.new TimeMap();

            System.out.printf("Test Set %d:\n", i + 1);
            for (Object[] step : testSets[i]) {
                String op = (String) step[0];
                String key = (String) step[1];
                int timestamp = (int) step[2];

                if (op.equals("set")) {
                    String value = (String) step[3];
                    timeMap.set(key, value, timestamp);
                    System.out.printf("  set(\"%s\", \"%s\", %d)\n", key, value, timestamp);
                    continue;
                }

                String expected = (String) step[3];
                String actual = timeMap.get(key, timestamp);
                boolean ok = expected.equals(actual);
                totalTests++;
                if (ok)
                    pass++;

                System.out.printf("  get(\"%s\", %d) => expected=\"%s\", actual=\"%s\" => %s\n",
                        key, timestamp, expected, actual, (ok ? "PASS" : "FAIL"));
            }
            System.out.println();
        }

        System.out.println("=".repeat(50));
        System.out.println("\nRunning tests for P_981_TimeBasedKeyValueStore.Solution2.TimeMap\n");
        int pass2 = 0;
        int totalTests2 = 0;

        for (int i = 0; i < testSets.length; i++) {
            Solution2 solution = outer.new Solution2();
            Solution2.TimeMap timeMap = solution.new TimeMap();

            System.out.printf("Test Set %d:\n", i + 1);
            for (Object[] step : testSets[i]) {
                String op = (String) step[0];
                String key = (String) step[1];
                int timestamp = (int) step[2];

                if (op.equals("set")) {
                    String value = (String) step[3];
                    timeMap.set(key, value, timestamp);
                    System.out.printf("  set(\"%s\", \"%s\", %d)\n", key, value, timestamp);
                    continue;
                }

                String expected = (String) step[3];
                String actual = timeMap.get(key, timestamp);
                boolean ok = expected.equals(actual);
                totalTests2++;
                if (ok)
                    pass2++;

                System.out.printf("  get(\"%s\", %d) => expected=\"%s\", actual=\"%s\" => %s\n",
                        key, timestamp, expected, actual, (ok ? "PASS" : "FAIL"));
            }
            System.out.println();
        }

        System.out.println("=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution.TimeMap (brute force): %d/%d tests passed\n", pass, totalTests);
        System.out.printf("Solution2.TimeMap (binary search): %d/%d tests passed\n", pass2, totalTests2);
    }
}
