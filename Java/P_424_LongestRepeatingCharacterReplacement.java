public class P_424_LongestRepeatingCharacterReplacement {
    /*
    Frequency array + two pointer + greedy approach.
    
    Time: O(n)
    - O(n) to iterate through the string with a sliding window
    
    Space: O(1)
    - O(1) to store the uppercase letter counts using an array; A-Z max 26
    */
    class Solution {
        int[] charFreq = new int[26];

        public int characterReplacement(String s, int k) {
            int longest = 0;
            int left = 0;

            for (int right = 0; right < s.length(); right++) {
                char rightChar = s.charAt(right);
                charFreq[rightChar - 'A']++;

                int substringLength = right - left + 1;
                while (substringLength - getMostFrequent() > k && left <= right) {
                    char leftChar = s.charAt(left);
                    charFreq[leftChar - 'A']--;
                    left++;
                    substringLength--;
                }

                longest = Math.max(longest, substringLength);
            }

            return longest;
        }

        private int getMostFrequent() {
            int mostFreq = -1;
            for (int i : charFreq) {
                mostFreq = Math.max(mostFreq, i);
            }
            return mostFreq;
        }
    }

    public int v2(String s, int k) {
        int[] charFreq = new int[26];
        int longest = 0;
        int left = 0;
        int mostFrequent = 0;

        for (int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'A';
            charFreq[index]++;
            mostFrequent = Math.max(mostFrequent, charFreq[index]);

            int substringLength = right - left + 1;
            while (substringLength - mostFrequent > k && left <= right) {
                char leftChar = s.charAt(left);
                charFreq[leftChar - 'A']--;
                left++;
                substringLength--;
            }

            longest = Math.max(longest, substringLength);
        }

        return longest;
    }

    public static void main(String[] args) {
        P_424_LongestRepeatingCharacterReplacement outer = new P_424_LongestRepeatingCharacterReplacement();

        // Test cases: {s, k, expected}
        Object[][] tests = new Object[][] {
                { "ABAB", 2, 4 },
                { "AABABBA", 1, 4 },
                { "ABAB", 0, 1 },
                { "A", 0, 1 },
                { "AAAA", 0, 4 },
                { "AAAB", 0, 3 },
                { "BAAA", 0, 3 },
                { "ABAA", 0, 2 },
                { "ABBB", 2, 4 },
                { "ABCDE", 1, 2 },
                { "ABCDE", 5, 5 },
                { "ABCABCABC", 2, 4 },
                { "AAABBBAAA", 2, 5 },
                { "AAABBBAAA", 3, 9 },
                { "AABCD", 1, 3 },
                { "AAABABB", 1, 5 }
        };

        System.out.println("Running tests for P_424_LongestRepeatingCharacterReplacement.Solution.characterReplacement\n");
        int pass = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = (String) tests[i][0];
            int k = (int) tests[i][1];
            int expected = (int) tests[i][2];

            // Fresh instance per test, mirroring LeetCode, since charFreq is an instance field
            Solution solver = outer.new Solution();
            int actual = solver.characterReplacement(s, k);

            boolean ok = expected == actual;
            if (ok)
                pass++;
            System.out.printf("Test %d: s=\"%s\", k=%d => expected=%d, actual=%d => %s\n",
                    i + 1, s, k, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_424_LongestRepeatingCharacterReplacement.v2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            String s = (String) tests[i][0];
            int k = (int) tests[i][1];
            int expected = (int) tests[i][2];

            int actual = outer.v2(s, k);

            boolean ok = expected == actual;
            if (ok)
                pass2++;
            System.out.printf("Test %d: s=\"%s\", k=%d => expected=%d, actual=%d => %s\n",
                    i + 1, s, k, expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("characterReplacement: %d/%d tests passed\n", pass, tests.length);
        System.out.printf("v2: %d/%d tests passed\n", pass2, tests.length);
    }
}
