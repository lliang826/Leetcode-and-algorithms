public class P_190_ReverseBits {
    /*
    Binary string approach.
    */
    public int reverseBits(int n) {
        String s = Integer.toBinaryString(n);
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        for (int i = s.length(); i < 32; i++) {
            sb.append("0");
        }

        return Integer.parseUnsignedInt(sb.toString(), 2);
    }

    /*
    Bit manipulation approach.
    */
    public int reverseBits2(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            int lastBit = n & 1;
            res = res << 1 | lastBit;
            n = n >> 1;
        }

        return res;
    }

    public static void main(String[] args) {
        P_190_ReverseBits solver = new P_190_ReverseBits();

        // Test cases: {input n, expected value after reversing all 32 bits}
        int[][] tests = new int[][] {
                { 43261596, 964176192 },        // LeetCode example 1
                { 2147483644, 1073741822 },     // LeetCode example 2
                { 0, 0 },                       // no 1 bits, all 32 digits are padding
                { 2, 1073741824 },              // single low bit, leading zeros must become trailing zeros
                { 1073741824, 2 },              // 2^30, single high bit moves to the low end
                { 6, 1610612736 },              // 110, adjacent bits
                { 10, 1342177280 },             // 1010, alternating bits
                { 2147483646, 2147483646 },     // largest even int, bit pattern is a palindrome
                { 1, -2147483648 },             // odd input: result starts with a 1 bit, overflows parseInt
                { 2147483647, -2 },             // Integer.MAX_VALUE
                { -2147483648, 1 },             // Integer.MIN_VALUE, only the sign bit is set
                { -1, -1 },                     // all 32 bits set
                { -3, -1073741825 },            // negative input, >> fills with 1s from the left
        };

        System.out.println("Running tests for P_190_ReverseBits.reverseBits\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            int input = tests[i][0];
            int expected = tests[i][1];
            int actual = solver.reverseBits(input);

            boolean ok = expected == actual;
            if (ok)
                pass1++;
            System.out.printf("Test %d: n=%d (%s) => expected=%d, actual=%d => %s\n",
                    i + 1, input, Integer.toBinaryString(input), expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_190_ReverseBits.reverseBits2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int input = tests[i][0];
            int expected = tests[i][1];
            int actual = solver.reverseBits2(input);

            boolean ok = expected == actual;
            if (ok)
                pass2++;
            System.out.printf("Test %d: n=%d (%s) => expected=%d, actual=%d => %s\n",
                    i + 1, input, Integer.toBinaryString(input), expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("reverseBits: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("reverseBits2: %d/%d tests passed\n", pass2, tests.length);
    }
}
