public class P_191_NumberOf1Bits {
    public int hammingWeight(int n) {
        String s = Integer.toBinaryString(n);
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                count++;
            }
        }
        return count;
    }

    public int hammingWeight2(int n) {
        int count = 0;
        while (n != 0) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >> 1;
        }

        return count;
    }

    public static void main(String[] args) {
        P_191_NumberOf1Bits solver = new P_191_NumberOf1Bits();

        // Test cases: {input n, expected number of 1 bits}
        int[][] tests = new int[][] {
                { 11, 3 },                  // 1011, LeetCode example 1
                { 128, 1 },                 // 10000000, LeetCode example 2
                { 2147483645, 30 },         // LeetCode example 3
                { 1, 1 },                   // smallest input
                { 2147483647, 31 },         // Integer.MAX_VALUE, all 31 bits set
                { 1073741824, 1 },          // 2^30, highest single bit
                { 6, 2 },                   // 110, trailing zero
                { 255, 8 },                 // 11111111, contiguous 1s
                { 170, 4 },                 // 10101010, alternating bits
                { 1023, 10 },               // 1111111111
        };

        System.out.println("Running tests for P_191_NumberOf1Bits.hammingWeight\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            int input = tests[i][0];
            int expected = tests[i][1];
            int actual = solver.hammingWeight(input);

            boolean ok = expected == actual;
            if (ok)
                pass1++;
            System.out.printf("Test %d: n=%d (%s) => expected=%d, actual=%d => %s\n",
                    i + 1, input, Integer.toBinaryString(input), expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_191_NumberOf1Bits.hammingWeight2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int input = tests[i][0];
            int expected = tests[i][1];
            int actual = solver.hammingWeight2(input);

            boolean ok = expected == actual;
            if (ok)
                pass2++;
            System.out.printf("Test %d: n=%d (%s) => expected=%d, actual=%d => %s\n",
                    i + 1, input, Integer.toBinaryString(input), expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("hammingWeight: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("hammingWeight2: %d/%d tests passed\n", pass2, tests.length);
    }
}
