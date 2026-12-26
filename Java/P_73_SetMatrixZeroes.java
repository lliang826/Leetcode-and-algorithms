import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P_73_SetMatrixZeroes {
    public void setZeroes(int[][] matrix) {
        Set<Integer> rows = new HashSet<>();
        Set<Integer> columns = new HashSet<>();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    rows.add(i);
                    columns.add(j);
                }
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (rows.contains(i) || columns.contains(j)) {
                    matrix[i][j] = 0;
                }
            }
        }
    }

    public void setZeroes2(int[][] matrix) {
        boolean firstRowZeroes = false;
        boolean firstColumnZeroes = false;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                    if (i == 0) {
                        firstRowZeroes = true;
                    }
                    if (j == 0) {
                        firstColumnZeroes = true;
                    }
                }
            }
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (firstRowZeroes) {
            for (int i = 0; i < matrix[0].length; i++) {
                matrix[0][i] = 0;
            }
        }

        if (firstColumnZeroes) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }
    }

    public static void main(String[] args) {
        P_73_SetMatrixZeroes solver = new P_73_SetMatrixZeroes();

        // Test cases: {input matrix, expected matrix}
        int[][][][] tests = new int[][][][] {
                // LeetCode example 1: single zero in the middle
                { { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } }, { { 1, 0, 1 }, { 0, 0, 0 }, { 1, 0, 1 } } },
                // LeetCode example 2: two zeros in the first row
                { { { 0, 1, 2, 0 }, { 3, 4, 5, 2 }, { 1, 3, 1, 5 } }, { { 0, 0, 0, 0 }, { 0, 4, 5, 0 }, { 0, 3, 1, 0 } } },
                // No zeros, matrix is unchanged
                { { { 1, 2 }, { 3, 4 } }, { { 1, 2 }, { 3, 4 } } },
                // 1x1 zero
                { { { 0 } }, { { 0 } } },
                // 1x1 non-zero
                { { { 5 } }, { { 5 } } },
                // Single row
                { { { 1, 0, 3 } }, { { 0, 0, 0 } } },
                // Single column
                { { { 1 }, { 0 }, { 3 } }, { { 0 }, { 0 }, { 0 } } },
                // Zero in the first row only, first column must not be fully zeroed
                { { { 1, 0 }, { 3, 4 } }, { { 0, 0 }, { 3, 0 } } },
                // Zero in the first column only, first row must not be fully zeroed
                { { { 1, 2 }, { 0, 4 } }, { { 0, 2 }, { 0, 0 } } },
                // Extreme int values, so no value is safe to use as a sentinel
                { { { Integer.MIN_VALUE, -1 }, { Integer.MAX_VALUE, 0 } }, { { Integer.MIN_VALUE, 0 }, { 0, 0 } } },
                                // Zero in the top-left corner, both the first row and first column are zeroed
                                { { { 0, 1 }, { 1, 1 } }, { { 0, 0 }, { 0, 1 } } },
                                // Zeros in the first column and inner cells, the 3 in the first row must survive
                                { { { 1, 2, 3, 4 }, { 5, 0, 7, 8 }, { 0, 10, 11, 12 }, { 13, 14, 15, 0 } },
                                        { { 0, 0, 3, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 } } },
        };

        System.out.println("Running tests for P_73_SetMatrixZeroes.setZeroes\n");
        int pass1 = 0;
        for (int i = 0; i < tests.length; i++) {
            // setZeroes modifies the matrix in place, so run it on a copy
            int[][] input = tests[i][0];
            int[][] expected = tests[i][1];
            int[][] actual = Arrays.stream(input).map(int[]::clone).toArray(int[][]::new);
            solver.setZeroes(actual);

            boolean ok = Arrays.deepEquals(expected, actual);
            if (ok)
                pass1++;
            System.out.printf("Test %d: matrix=%s => expected=%s, actual=%s => %s\n",
                    i + 1, Arrays.deepToString(input), Arrays.deepToString(expected),
                    Arrays.deepToString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));

        System.out.println("\nRunning tests for P_73_SetMatrixZeroes.setZeroes2\n");
        int pass2 = 0;
        for (int i = 0; i < tests.length; i++) {
            int[][] input = tests[i][0];
            int[][] expected = tests[i][1];
            int[][] actual = Arrays.stream(input).map(int[]::clone).toArray(int[][]::new);
            solver.setZeroes2(actual);

            boolean ok = Arrays.deepEquals(expected, actual);
            if (ok)
                pass2++;
            System.out.printf("Test %d: matrix=%s => expected=%s, actual=%s => %s\n",
                    i + 1, Arrays.deepToString(input), Arrays.deepToString(expected),
                    Arrays.deepToString(actual), (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("setZeroes: %d/%d tests passed\n", pass1, tests.length);
        System.out.printf("setZeroes2: %d/%d tests passed\n", pass2, tests.length);
    }
}
