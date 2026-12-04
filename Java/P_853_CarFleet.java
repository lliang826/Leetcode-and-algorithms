import java.util.Arrays;

public class P_853_CarFleet {
    /*
    
    */
    public int carFleet(int target, int[] position, int[] speed) {
        double[][] time = new double[position.length][2];
        for (int i = 0; i < position.length; i++) {
            time[i] = new double[] {(double) position[i], (double) (target - position[i]) / speed[i]};
        }

        Arrays.sort(time, (a, b) -> {
            return Double.compare(b[0], a[0]);
        });

        double fleetTime = time[0][1];
        int count = 1;
        for (int i = 1; i < time.length; i++) {
            if (time[i][1] > fleetTime) {
                count++;
                fleetTime = time[i][1];
            }
        }

        return count;
    }

    public static void main(String[] args) {
        P_853_CarFleet solver = new P_853_CarFleet();

        // Test cases: {target, position[], speed[], expected}
        Object[][] tests = new Object[][] {
            // Test 1: LeetCode example 1
            { 12, new int[] { 10, 8, 0, 5, 3 }, new int[] { 2, 4, 1, 1, 3 }, 3 },
            // Test 2: LeetCode example 2 - single car
            { 10, new int[] { 3 }, new int[] { 3 }, 1 },
            // Test 3: LeetCode example 3 - everyone gets stuck behind the slow front car
            { 100, new int[] { 0, 2, 4 }, new int[] { 4, 2, 1 }, 1 },
            // Test 4: Chain merge - fleetTime must stay at the leader's time (6), not drop to 2.67
            { 10, new int[] { 0, 4, 2 }, new int[] { 2, 1, 3 }, 1 },
            // Test 5: Fast car joins slow leader (5 vs 1.5), then a car with time 4 must still join (4 <= 5)
            { 10, new int[] { 5, 4, 2 }, new int[] { 1, 4, 2 }, 1 },
            // Test 6: Unsorted input - times by position are 3, 5, 4 => 2 fleets
            { 10, new int[] { 7, 5, 2 }, new int[] { 1, 1, 2 }, 2 },
            // Test 7: Same speed, nobody catches up => every car is its own fleet
            { 10, new int[] { 0, 3, 6 }, new int[] { 1, 1, 1 }, 3 },
            // Test 8: Catching up exactly at the target still counts as one fleet (both times = 5)
            { 10, new int[] { 5, 0 }, new int[] { 1, 2 }, 1 },
            // Test 9: Integer division trap - times 1.5 vs 1.67 would both floor to 1 and wrongly merge
            { 10, new int[] { 7, 5 }, new int[] { 2, 3 }, 2 },
            // Test 10: Fast car at the front, slower cars behind can't catch up
            { 20, new int[] { 18, 10, 0 }, new int[] { 1, 2, 1 }, 3 },
            // Test 11: Mixed - times by position are 1.5, 4.67, 2 => 2 fleets
            { 20, new int[] { 6, 2, 17 }, new int[] { 3, 9, 2 }, 2 },
            // Test 12: Car starting at position 0 with target 1
            { 1, new int[] { 0 }, new int[] { 1 }, 1 }
        };

        System.out.println("Running tests for P_853_CarFleet.carFleet\n");
        int pass = 0;

        for (int i = 0; i < tests.length; i++) {
            int target = (int) tests[i][0];
            int[] position = (int[]) tests[i][1];
            int[] speed = (int[]) tests[i][2];
            int expected = (int) tests[i][3];
            int actual = solver.carFleet(target, position, speed);

            boolean ok = expected == actual;
            if (ok) pass++;

            System.out.printf("Test %d: target=%d, position=%s, speed=%s => expected=%d, actual=%d => %s\n",
                    i + 1, target, Arrays.toString(position), Arrays.toString(speed),
                    expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("carFleet: %d/%d tests passed\n", pass, tests.length);
    }
}
