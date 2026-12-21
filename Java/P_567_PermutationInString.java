import java.util.HashMap;
import java.util.Map;

public class P_567_PermutationInString {
    /*
    Frequency hashmap + fixed sliding window approach.
    
    Time: O(n + m * 26) => O(n + m)
    - O(n) to iterate through s1
    - O(m) to iterate through s2 with a sliding window, each character is added and
    removed from the window at most once
    - O(26) to iterate through the frequency map

    Space: O(26) => O(1)
    - O(26) for the frequency map
    */
    class Solution {
        Map<Character, Integer> freq = new HashMap<>();

        public boolean checkInclusion(String s1, String s2) {
            for (int i = 0; i < s1.length(); i++) {
                char c = s1.charAt(i);
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }

            int left = 0;
            for (int right = 0; right < s2.length(); right++) {
                char charRight = s2.charAt(right);
                freq.put(charRight, freq.getOrDefault(charRight, 0) - 1);

                if (right - left + 1 > s1.length()) {
                    char charLeft = s2.charAt(left);
                    freq.put(charLeft, freq.getOrDefault(charLeft, 0) + 1);
                    left++;
                }

                if (checkFreq()) {
                    return true;
                }
            }

            return false;
        }

        private boolean checkFreq() {
            for (int value : freq.values()) {
                if (value != 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /*
    Frequency array + fixed sliding window. Almost identical to the solution above,
    but we use an array instead of a hashmap. Same time and space complexities, but
    faster because no hash function is needed.

    Time: O(n + m * 26) => O(n + m)
    - O(n) to iterate through s1
    - O(m) to iterate through s2 with a sliding window, each character is added and
    removed from the window at most once
    - O(26) to iterate through the frequency array

    Space: O(26) => O(1)
    - O(26) for the frequency array
    */
    class Solution2 {
        public boolean checkInclusion(String s1, String s2) {
            int[] arr = new int[26];
            for (int i = 0; i < s1.length(); i++) {
                char c = s1.charAt(i);
                arr[c - 'a']++;
            }

            int left = 0;
            for (int right = 0; right < s2.length(); right++) {
                arr[s2.charAt(right) - 'a']--;

                if (right - left + 1 > s1.length()) {
                    arr[s2.charAt(left) - 'a']++;
                    left++;
                }

                if (checkAllZeroFreq(arr)) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkAllZeroFreq(int[] arr) {
            for (int i : arr) {
                if (i != 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /*
    Similar to Solution2, frequency array and fixed sliding window approach.
    
    But instead of iterating through the freq array to check if the current
    window contains a permutation, we can track the number of zeroes (there
    must be exactly 26 zeroes for a window to contain a permutation).
    
    Same time and space complexities as Solution2, but slightly faster since
    we don't have to iterate through the frequency array.
    
    Time: O(n + m), where n is the length of s1 and m is the length of s2
    
    Space: O(26) => O(1)
    */
    class Solution3 {
        int zeroes = 26;
        int[] arr = new int[26];

        public boolean checkInclusion(String s1, String s2) {
            for (int i = 0; i < s1.length(); i++) {
                updateZeroes(s1.charAt(i) - 'a', 1);
            }

            int left = 0;
            for (int right = 0; right < s2.length(); right++) {
                updateZeroes(s2.charAt(right) - 'a', -1);

                if (right - left + 1 > s1.length()) {
                    updateZeroes(s2.charAt(left) - 'a', 1);
                    left++;
                }

                if (zeroes == 26) {
                    return true;
                }
            }
            return false;
        }

        private void updateZeroes(int index, int delta) {
            if (arr[index] == 0) {
                zeroes--;
            }
            arr[index] += delta;
            if (arr[index] == 0) {
                zeroes++;
            }
        }
    }

    public static void main(String[] args) {
        P_567_PermutationInString outer = new P_567_PermutationInString();

        // Test cases: {s1, s2, expected}
        Object[][] tests = new Object[][] {
                { "ab", "eidbaooo", true }, // LeetCode example 1: match in the middle
                { "ab", "eidboaoo", false }, // LeetCode example 2: right chars, never adjacent
                { "ab", "ba", true }, // match is the very first window
                { "ab", "xab", true }, // match is the last window; extra char must leave cleanly
                { "ab", "aaab", true }, // surplus 'a's must be tracked as negative counts
                { "adc", "dcda", true }, // match after one slide
                { "a", "a", true }, // single char, equal strings
                { "a", "b", false }, // single char, no match
                { "ab", "a", false }, // s2 shorter than s1
                { "hello", "ooolleoooleh", false }, // partial window with no extras must not count as match
                { "abc", "bbbca", true }, // duplicates before the match
                { "aab", "abab", true }, // s1 with a repeated letter
                { "abc", "aabbcc", false }, // all letters present, but never in one window
                { "abcd", "dcba", true }, // whole s2 is the permutation
                { "xyz", "aaaaaaaaaa", false } // no shared letters at all
        };

        System.out.println("Running tests for P_567_PermutationInString.Solution.checkInclusion (HashMap)\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s1 = (String) tests[i][0];
            String s2 = (String) tests[i][1];
            boolean expected = (boolean) tests[i][2];

            boolean actual = outer.new Solution().checkInclusion(s1, s2);

            boolean ok = expected == actual;
            if (ok)
                pass1++;
            System.out.printf("Test %d: s1=\"%s\", s2=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s1, s2, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_567_PermutationInString.Solution2.checkInclusion (int[26] scan)\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s1 = (String) tests[i][0];
            String s2 = (String) tests[i][1];
            boolean expected = (boolean) tests[i][2];

            boolean actual = outer.new Solution2().checkInclusion(s1, s2);

            boolean ok = expected == actual;
            if (ok)
                pass2++;
            System.out.printf("Test %d: s1=\"%s\", s2=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s1, s2, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_567_PermutationInString.Solution3.checkInclusion (zeroes counter)\n");
        int pass3 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s1 = (String) tests[i][0];
            String s2 = (String) tests[i][1];
            boolean expected = (boolean) tests[i][2];

            // Fresh instance per test, mirroring LeetCode, since zeroes and arr are
            // instance fields
            boolean actual = outer.new Solution3().checkInclusion(s1, s2);

            boolean ok = expected == actual;
            if (ok)
                pass3++;
            System.out.printf("Test %d: s1=\"%s\", s2=\"%s\" => expected=%b, actual=%b => %s\n",
                    i + 1, s1, s2, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution (HashMap): %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("Solution2 (int[26] scan): %d/%d tests passed\n", pass2, tests.length);
        System.out.printf("Solution3 (zeroes counter): %d/%d tests passed\n", pass3, tests.length);
    }
}
