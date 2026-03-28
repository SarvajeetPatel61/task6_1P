package sit707_week6;

/**
 * Part B: Two functions demonstrating conditional loops.
 *
 * (a) sumUpTo      - conditional loop with simple statements in body
 * (b) countEvens   - conditional loop with conditional statement in body
 */
public class LoopFunctions {

    /**
     * Part B(a): Conditional loop with simple instructions in the loop body.
     * Calculates the sum of all integers from 1 to n (inclusive).
     *
     * @param n upper bound (must be >= 0)
     * @return sum of 1 + 2 + ... + n
     */
    public static int sumUpTo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        int sum = 0;
        int i = 1;
        while (i <= n) {        // conditional loop
            sum = sum + i;      // simple instruction in loop body
            i++;
        }
        return sum;
    }

    /**
     * Part B(b): Conditional loop with a conditional statement in the loop body.
     * Counts how many even numbers exist in the range [1, n].
     *
     * @param n upper bound (must be >= 0)
     * @return count of even numbers from 1 to n
     */
    public static int countEvens(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        int count = 0;
        for (int i = 1; i <= n; i++) {      // conditional loop
            if (i % 2 == 0) {               // conditional statement in loop body
                count++;
            }
        }
        return count;
    }
}
