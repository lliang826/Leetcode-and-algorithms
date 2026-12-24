import java.util.HashMap;
import java.util.Map;

public class P_208_ImplementTriePrefixTree {
    /*
    A trie is a prefix tree data structure used to efficiently store and retrieve characters
    in a dataset of strings. A hashset or a hashmap is very efficient for string lookup,
    but when we need to check for a prefix (if a string starts with a certain pattern),
    a trie is much faster than iterating through all strings, and iterating through all
    characters within each string.
    
    In a trie, each node has up to one child node for each letter. Since the characters have a given
    range (e.g., all lowercase or all uppercase letters), we can use an array in each node,
    where the index represents the character. Or we can use a hashmap.
    A single downward path represents a string (the last character/node should have a boolean
    to denote the end of the string).
    
    Time: all 3 methods are O(n)
    - O(n) for insert(), iterating through all characters in the input word
    - O(n) for search(), iterating through all characters in the input word
    - O(n) for startsWith(), iterating through all characters in the input word
    
    Space: O(# of inputs * m), where m is the average length of each input word
    */
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean end = false;
        }

        class Trie {
            private TrieNode root;

            public Trie() {
                root = new TrieNode();
            }

            public void insert(String word) {
                TrieNode curr = root;
                for (int i = 0; i < word.length(); i++) {
                    char c = word.charAt(i);
                    int index = c - 'a';
                    if (curr.children[index] == null) {
                        curr.children[index] = new TrieNode();
                    }
                    curr = curr.children[index];
                }
                curr.end = true;
            }

            public boolean search(String word) {
                TrieNode curr = root;
                for (int i = 0; i < word.length(); i++) {
                    char c = word.charAt(i);
                    int index = c - 'a';
                    if (curr.children[index] == null) {
                        return false;
                    } else {
                        curr = curr.children[index];
                    }
                }
                return curr.end;
            }

            public boolean startsWith(String prefix) {
                TrieNode curr = root;
                for (int i = 0; i < prefix.length(); i++) {
                    char c = prefix.charAt(i);
                    int index = c - 'a';
                    if (curr.children[index] == null) {
                        return false;
                    } else {
                        curr = curr.children[index];
                    }
                }
                return true;
            }
        }
    }

    /*
    Similar to the solution above, but we use a helper method for the repeated
    code in search() and startsWith().
    
    Same time and space complexities as Solution1.
    */
    class Solution2 {
        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean end = false;
        }

        class Trie {
            private TrieNode root;

            public Trie() {
                root = new TrieNode();
            }

            public void insert(String word) {
                TrieNode curr = root;
                for (int i = 0; i < word.length(); i++) {
                    char c = word.charAt(i);
                    int index = c - 'a';
                    if (curr.children[index] == null) {
                        curr.children[index] = new TrieNode();
                    }
                    curr = curr.children[index];
                }
                curr.end = true;
            }

            public boolean search(String word) {
                TrieNode curr = root;
                curr = findNode(word, curr);
                if (curr == null) {
                    return false;
                }
                return curr.end;
            }

            public boolean startsWith(String prefix) {
                TrieNode curr = root;
                return findNode(prefix, curr) != null;
            }

            private TrieNode findNode(String prefix, TrieNode curr) {
                for (int i = 0; i < prefix.length(); i++) {
                    char c = prefix.charAt(i);
                    int index = c - 'a';
                    if (curr.children[index] == null) {
                        return null;
                    } else {
                        curr = curr.children[index];
                    }
                }
                return curr;
            }
        }
    }

    /*
    Hashmap approach instead of array.
    
    Same time and space complexities as the solutions above.
    */
    class Solution3 {
        class TrieNode {
            Map<Character, TrieNode> map = new HashMap<>();
            boolean end = false;
        }

        class Trie {
            private TrieNode root;

            public Trie() {
                root = new TrieNode();
            }

            public void insert(String word) {
                TrieNode curr = root;
                for (int i = 0; i < word.length(); i++) {
                    char c = word.charAt(i);
                    if (!curr.map.containsKey(c)) {
                        TrieNode next = new TrieNode();
                        curr.map.put(c, next);
                        curr = next;
                    } else {
                        curr = curr.map.get(c);
                    }
                }
                curr.end = true;
            }

            public boolean search(String word) {
                TrieNode curr = root;
                curr = findNode(word, curr);
                if (curr == null) {
                    return false;
                }
                return curr.end;
            }

            public boolean startsWith(String prefix) {
                TrieNode curr = root;
                return findNode(prefix, curr) != null;
            }

            private TrieNode findNode(String prefix, TrieNode curr) {
                for (int i = 0; i < prefix.length(); i++) {
                    char c = prefix.charAt(i);
                    if (!curr.map.containsKey(c)) {
                        return null;
                    } else {
                        curr = curr.map.get(c);
                    }
                }
                return curr;
            }
        }
    }

    public static void main(String[] args) {
        P_208_ImplementTriePrefixTree outer = new P_208_ImplementTriePrefixTree();

        // Each test set runs on a fresh Trie: {operation, argument, expected} (expected is null for insert)
        String[][][] testSets = new String[][][] {
            // Test 1: Example from LeetCode
            {
                { "insert", "apple", null },
                { "search", "apple", "true" },
                { "search", "app", "false" },
                { "startsWith", "app", "true" },
                { "insert", "app", null },
                { "search", "app", "true" }
            },
            // Test 2: Empty trie - nothing should be found
            {
                { "search", "a", "false" },
                { "startsWith", "a", "false" }
            },
            // Test 3: Prefix is not a word; going past the end of a word fails
            {
                { "insert", "abc", null },
                { "search", "ab", "false" },
                { "startsWith", "ab", "true" },
                { "startsWith", "abc", "true" },
                { "search", "abcd", "false" },
                { "startsWith", "abcd", "false" }
            },
            // Test 4: Duplicate inserts are harmless
            {
                { "insert", "hello", null },
                { "insert", "hello", null },
                { "search", "hello", "true" },
                { "search", "hell", "false" }
            },
            // Test 5: Branching on shared prefixes
            {
                { "insert", "car", null },
                { "insert", "card", null },
                { "insert", "care", null },
                { "insert", "cat", null },
                { "search", "ca", "false" },
                { "search", "car", "true" },
                { "search", "card", "true" },
                { "search", "care", "true" },
                { "search", "cat", "true" },
                { "search", "cart", "false" },
                { "startsWith", "car", "true" },
                { "startsWith", "cb", "false" }
            },
            // Test 6: Single-character words
            {
                { "insert", "a", null },
                { "search", "a", "true" },
                { "startsWith", "a", "true" },
                { "search", "b", "false" },
                { "search", "aa", "false" }
            },
            // Test 7: Longer word first, then a shorter word along the same path
            {
                { "insert", "application", null },
                { "search", "app", "false" },
                { "startsWith", "appl", "true" },
                { "insert", "app", null },
                { "search", "app", "true" },
                { "search", "appl", "false" },
                { "search", "application", "true" }
            },
            // Test 8: Disjoint words, including boundary letters 'a' and 'z'
            {
                { "insert", "z", null },
                { "insert", "abc", null },
                { "search", "z", "true" },
                { "startsWith", "z", "true" },
                { "startsWith", "y", "false" },
                { "search", "zabc", "false" }
            },
            // Test 9: Full alphabet - every child index 0..25 along one path
            {
                { "insert", "abcdefghijklmnopqrstuvwxyz", null },
                { "search", "abcdefghijklmnopqrstuvwxyz", "true" },
                { "search", "abcdefghijklmnopqrstuvwxy", "false" },
                { "startsWith", "abcdefghijklm", "true" },
                { "startsWith", "bcd", "false" }
            }
        };

        System.out.println("Running tests for P_208_ImplementTriePrefixTree.Solution.Trie\n");
        int pass = 0;
        int totalTests = 0;

        for (int i = 0; i < testSets.length; i++) {
            Solution solution = outer.new Solution();
            Solution.Trie trie = solution.new Trie();
            String[][] testCase = testSets[i];

            System.out.printf("Test Set %d:\n", i + 1);
            for (int j = 0; j < testCase.length; j++) {
                String op = testCase[j][0];
                String arg = testCase[j][1];
                String expectedStr = testCase[j][2];

                if (op.equals("insert")) {
                    trie.insert(arg);
                    System.out.printf("  insert(\"%s\")\n", arg);
                    continue;
                }

                boolean expected = Boolean.parseBoolean(expectedStr);
                boolean actual = op.equals("search") ? trie.search(arg) : trie.startsWith(arg);

                boolean ok = expected == actual;
                totalTests++;
                if (ok) pass++;

                System.out.printf("  %s(\"%s\") => expected=%b, actual=%b => %s\n",
                        op, arg, expected, actual, (ok ? "PASS" : "FAIL"));
            }
            System.out.println();
        }
        System.out.printf("Summary: %d/%d tests passed.\n", pass, totalTests);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("Running tests for P_208_ImplementTriePrefixTree.Solution2.Trie\n");
        int pass2 = 0;
        int totalTests2 = 0;

        for (int i = 0; i < testSets.length; i++) {
            Solution2 solution = outer.new Solution2();
            Solution2.Trie trie = solution.new Trie();
            String[][] testCase = testSets[i];

            System.out.printf("Test Set %d:\n", i + 1);
            for (int j = 0; j < testCase.length; j++) {
                String op = testCase[j][0];
                String arg = testCase[j][1];
                String expectedStr = testCase[j][2];

                if (op.equals("insert")) {
                    trie.insert(arg);
                    System.out.printf("  insert(\"%s\")\n", arg);
                    continue;
                }

                boolean expected = Boolean.parseBoolean(expectedStr);
                boolean actual = op.equals("search") ? trie.search(arg) : trie.startsWith(arg);

                boolean ok = expected == actual;
                totalTests2++;
                if (ok) pass2++;

                System.out.printf("  %s(\"%s\") => expected=%b, actual=%b => %s\n",
                        op, arg, expected, actual, (ok ? "PASS" : "FAIL"));
            }
            System.out.println();
        }
        System.out.printf("Summary: %d/%d tests passed.\n", pass2, totalTests2);

        // Extra tests for Solution3 only: map children accept any character, unlike the 26-slot arrays
        String[][][] extendedTestSets = new String[][][] {
            // Test 10: Uppercase, digits, and symbols; lookups are case-sensitive
            {
                { "insert", "Hello", null },
                { "insert", "C++", null },
                { "insert", "a1-b2", null },
                { "search", "Hello", "true" },
                { "search", "hello", "false" },
                { "startsWith", "He", "true" },
                { "startsWith", "he", "false" },
                { "search", "C++", "true" },
                { "search", "C+", "false" },
                { "startsWith", "C+", "true" },
                { "startsWith", "a1-", "true" },
                { "search", "a1-b2", "true" }
            }
        };

        System.out.println("\n" + "=".repeat(50));
        System.out.println("Running tests for P_208_ImplementTriePrefixTree.Solution3.Trie\n");
        int pass3 = 0;
        int totalTests3 = 0;

        String[][][][] solution3Suites = new String[][][][] { testSets, extendedTestSets };
        int setNumber = 0;
        for (String[][][] suite : solution3Suites) {
            for (int i = 0; i < suite.length; i++) {
                Solution3 solution = outer.new Solution3();
                Solution3.Trie trie = solution.new Trie();
                String[][] testCase = suite[i];

                System.out.printf("Test Set %d:\n", ++setNumber);
                for (int j = 0; j < testCase.length; j++) {
                    String op = testCase[j][0];
                    String arg = testCase[j][1];
                    String expectedStr = testCase[j][2];

                    if (op.equals("insert")) {
                        trie.insert(arg);
                        System.out.printf("  insert(\"%s\")\n", arg);
                        continue;
                    }

                    boolean expected = Boolean.parseBoolean(expectedStr);
                    boolean actual = op.equals("search") ? trie.search(arg) : trie.startsWith(arg);

                    boolean ok = expected == actual;
                    totalTests3++;
                    if (ok) pass3++;

                    System.out.printf("  %s(\"%s\") => expected=%b, actual=%b => %s\n",
                            op, arg, expected, actual, (ok ? "PASS" : "FAIL"));
                }
                System.out.println();
            }
        }
        System.out.printf("Summary: %d/%d tests passed.\n", pass3, totalTests3);

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("Solution.Trie: %d/%d tests passed\n", pass, totalTests);
        System.out.printf("Solution2.Trie: %d/%d tests passed\n", pass2, totalTests2);
        System.out.printf("Solution3.Trie: %d/%d tests passed\n", pass3, totalTests3);
    }
}
