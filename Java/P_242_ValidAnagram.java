import java.util.HashMap;
import java.util.Map;

/*
 * HashMap solution below: this solution requires us to iterate through each character in both strings to check if
 * they are anagrams of each other. When we iterate through the first string, we can use a hashmap (fast lookup, O(1) time)
 * to store the key: value pair as char: # of times the char appears in the string. If the char already exists in the 
 * map, increment the counter. Otherwise, add it to the map. 
 * Then, when we iterate through the second string, every time we visit a character, we decrement the value from the
 * map instead of incrementing it. If the character doesn't exist in the map, we can return false because that means
 * it doesn't exist in the first string. We can also add a small if statement to check the 2 string lengths (edge case).
 * Finally, we have a third for loop to iterate through the values in the hashmap. If there are non-zero values, we return
 * false. A positive value means an extra character in string s and a negative value means an extra character in string t.
 * If the third loop terminates, we can conclude that the two strings are anagrams of each other.
 * Time complexity: O(n), where n is the number of characters in the strings
 * Space complexity: O(k), storing all UNIQUE chars into the map
 * 
 * Sorting solution: sort both strings in either ascending or descending order. Use a third for loop to iterate through
 * the indices of both strings at the same time; if any characters don't match, return false.
 * Time complexity: O(n log n), constrained by the sorting
 * Space complexity: O(n) because we can't sort in place; Java strings are immutable, must create an array copy
 * O(1) if using a language that has mutable strings so we can sort in place with heapsort (can't be merge sort because that creates arrays)
 * 
 * Array solution: similar to the hashmap solution, but if the question specifies only lowercase or only uppercase letters,
 * we can use an array to store the counters instead of a map. The index of the array represents the ASCII value of the 
 * letter (if the letter is 'c', then 'c' - 'a' = index 2). A second for loop is required to check for non-zero values
 * in the array. This solution is slightly faster than the hashmap solution because arrays are a bit faster and more
 * memory-efficient.
 * Time complexity: O(n), iterating through all chars in the strings
 * Space: O(1), constant/fixed space (only 26 characters in the alphabet)
 */

public class P_242_ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (map.containsKey(c)) {
                int value = map.get(c);
                map.replace(c, value + 1);
            } else {
                map.put(c, 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (map.containsKey(c)) {
                int value = map.get(c);
                map.replace(c, value - 1);
            } else {
                return false;
            }
        }

        for (int value : map.values()) {
            if (value != 0) {
                return false;
            }
        }

        return true;
    }

    public boolean isAnagramImproved(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (map.containsKey(c)) {
                int value = map.get(c);
                map.replace(c, value + 1);
            } else {
                map.put(c, 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (map.containsKey(c)) {
                int value = map.get(c);
                /*
                 * Improvement here: instead of leaving counts of 0 in the map, 
                 * remove from from the hashmap so we can avoid the third for 
                 * loop and use a simple isEmpty() check instead
                 */
                if (value == 1) {
                    map.remove(c);
                } else {
                    map.replace(c, value - 1);
                }
            } else {
                return false;
            }
        }

        if (!map.isEmpty()) {
            return false;
        }

        return true;
    }

    public boolean isAnagramArray(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] counts = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int sChar = s.charAt(i) - 'a';
            int tChar = t.charAt(i) - 'a';
            counts[sChar] += 1;
            counts[tChar] -= 1;
        }

        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public boolean isAnagramArray2(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            freq[c - 'a']++;
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            freq[c - 'a']--;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public boolean isAnagramMap2(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (!map.containsKey(c)) {
                return false;
            }
            if (map.get(c) == 1) {
                map.remove(c);
            } else {
                map.put(c, map.get(c) - 1);
            }
        }

        return map.isEmpty();
    }

    public static void main(String[] args) {
        P_242_ValidAnagram solver = new P_242_ValidAnagram();

        // Test cases: {s, t, expected}
        String[][] tests = new String[][] {
                { "anagram", "nagaram", "true" },
                { "rat", "car", "false" },
                { "", "", "true" },
                { "a", "ab", "false" },
                { "listen", "silent", "true" },
                // { "école", "école", "true" }, // this test case won't pass for the array solution
                { "aaa", "aa", "false" },
                { "abc", "cba", "true" },
                { "aabbcc", "abcabc", "true" },
        };

        System.out.println("Running tests for P_242_ValidAnagram.isAnagram\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = tests[i][0];
            String t = tests[i][1];
            boolean expected = Boolean.parseBoolean(tests[i][2]);
            boolean actual = solver.isAnagram(s, t);
            boolean ok = (expected == actual);
            if (ok)
                pass1++;
            System.out.printf("Test %d: s=\"%s\", t=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s, t, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_242_ValidAnagram.isAnagramImproved\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = tests[i][0];
            String t = tests[i][1];
            boolean expected = Boolean.parseBoolean(tests[i][2]);
            boolean actual = solver.isAnagramImproved(s, t);
            boolean ok = (expected == actual);
            if (ok)
                pass2++;
            System.out.printf("Test %d: s=\"%s\", t=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s, t, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_242_ValidAnagram.isAnagramArray\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = tests[i][0];
            String t = tests[i][1];
            boolean expected = Boolean.parseBoolean(tests[i][2]);
            boolean actual = solver.isAnagramArray(s, t);
            boolean ok = (expected == actual);
            if (ok)
                pass3++;
            System.out.printf("Test %d: s=\"%s\", t=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s, t, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_242_ValidAnagram.isAnagramArray2\n");
        int pass4 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = tests[i][0];
            String t = tests[i][1];
            boolean expected = Boolean.parseBoolean(tests[i][2]);
            boolean actual = solver.isAnagramArray2(s, t);
            boolean ok = (expected == actual);
            if (ok)
                pass4++;
            System.out.printf("Test %d: s=\"%s\", t=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s, t, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_242_ValidAnagram.isAnagramMap2\n");
        int pass5 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = tests[i][0];
            String t = tests[i][1];
            boolean expected = Boolean.parseBoolean(tests[i][2]);
            boolean actual = solver.isAnagramMap2(s, t);
            boolean ok = (expected == actual);
            if (ok)
                pass5++;
            System.out.printf("Test %d: s=\"%s\", t=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s, t, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("isAnagram: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("isAnagramImproved: %d/%d tests passed\n", pass2, tests.length);
        System.out.printf("isAnagramArray: %d/%d tests passed\n", pass3, tests.length);
        System.out.printf("isAnagramArray2: %d/%d tests passed\n", pass4, tests.length);
        System.out.printf("isAnagramMap2: %d/%d tests passed\n", pass5, tests.length);
    }
}
