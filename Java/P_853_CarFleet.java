import java.util.Arrays;
import java.util.Stack;

public class P_853_CarFleet {
    /*
    Sorting + greedy.

    There are a few tricky parts to this problem. The first is identifying that we need
    to calculate the time it takes for each car to reach the target based on its starting
    position and its speed. I originally wrote out each car's simulation using [position,
    speed] and each step below.

    (10 - 7) / 1 = 3    [7, 1] 7 8 9 10
    (10 - 4) / 2 = 3    [4, 2] 4 6 8 10
    (10 - 1) / 2 = 4.5  [1, 2] 1 3 5 7  9
    (10 - 0) / 1 = 10   [0, 1] 0 1 2 3  4 5 6 7 8 9 10

    (10 - 4) / 2 = 3    [4, 2] 4 6 8 10
    (10 - 1) / 3 = 3    [1, 3] 1 4 7 10

    (10 - 4) / 1 = 6    [4, 1]
    (10 - 2) / 3 = 2.67 [2, 3]
    (10 - 0) / 2 = 5    [0, 2]

    Calculating each car's position hour by hour through brute force would have been
    very inefficient, so we need something else to quantify each car. We are given each
    car's position and speed, so we can use algebra to find its time to target.

    target = position + speed * time
    target - position = speed * time
    TIME = (target - position) / speed

    Once we have the time for each car, we need to sort the cars based on their starting
    positions, because "a car can not pass another car ahead of it". That means if a
    farther car (smaller initial position) takes equal or less time to reach the target,
    it will catch up to the fleet in front and join it.

    Since each car has 2 important pieces of info, position and time, we can create a 2D
    time array and then sort it in descending order so the closer cars (larger initial
    position) come first.

    The problem constraints state that there is at least one car, which means that there
    is at least 1 fleet, so the count starts at 1. If Car B is behind Car A, and Car B
    has a smaller or equal time, it forms a fleet and must drive at the same speed as Car A - 
    that means if an index has a smaller position value and smaller time value than the
    fleetTime in front of it, we don't do anything, we don't increment the counter. We don't
    update the fleetTime either because the fleetTime stays the same - it's the time of
    the slowest car.

    On the other hand, if a later index has a larger time, we know that it will never 
    catch up to the fleet in front, which means that this is a new fleet, and this new
    fleet sets the new fleetTime.

    This approach is considered greedy because at each iteration, we only consider larger
    times when we count the fleets.

    Time: O(n + n log n + n) => O(n log n)
    - O(n) to iterate through all the positions and speeds
    - O(n log n) to sort the positions (and times)
    - O(n) to iterate through the times

    Space: O(n)
    - O(n) for the time array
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

    /*
    Sorting + monotonic stack.

    Similar to the solution above, but we use a monotonic stack to count the fleets. The stack's
    size represents the number of fleets, which means that it must be in ascending time values -
    if a later index has a larger time, we push it onto the stack. If a later index has a smaller
    time, we do nothing.

    Same time and space complexities as the solution above, but this approach also has O(n) for 
    the stack.
    */
    public int v2(int target, int[] position, int[] speed) {
        double[][] time = new double[position.length][2];
        for (int i = 0; i < position.length; i++) {
            time[i] =
                new double[] {(double) position[i], (double) (target - position[i]) / speed[i]};
        }

        Arrays.sort(time, (a, b) -> {
            return Double.compare(b[0], a[0]);
        });

        Stack<Double> stack = new Stack<>();
        for (double[] t : time) {
            if (stack.isEmpty() || stack.peek() < t[1]) {
                stack.push(t[1]);
            }
        }

        return stack.size();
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

        System.out.println("\nRunning tests for P_853_CarFleet.v2\n");
        int pass2 = 0;

        for (int i = 0; i < tests.length; i++) {
            int target = (int) tests[i][0];
            int[] position = (int[]) tests[i][1];
            int[] speed = (int[]) tests[i][2];
            int expected = (int) tests[i][3];
            int actual = solver.v2(target, position, speed);

            boolean ok = expected == actual;
            if (ok) pass2++;

            System.out.printf("Test %d: target=%d, position=%s, speed=%s => expected=%d, actual=%d => %s\n",
                    i + 1, target, Arrays.toString(position), Arrays.toString(speed),
                    expected, actual, (ok ? "PASS" : "FAIL"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.printf("Overall Summary:\n");
        System.out.printf("carFleet: %d/%d tests passed\n", pass, tests.length);
        System.out.printf("v2: %d/%d tests passed\n", pass2, tests.length);
    }
}
