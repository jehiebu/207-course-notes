/**
 * Exercise (Chapter 1: Introduction to Java) — while loops and integer
 * arithmetic.
 *
 * Complete {@link #digitSum(int)} below using a while loop.
 *
 * Relevant reading: 1.8.3. while Loops (and 1.2. Variables and Types).
 */
public class DigitSum {

    public static void main(String[] args) {
        // Should print 15 (1 + 2 + 3 + 4 + 5) once digitSum is implemented.
        System.out.println("digitSum(123) = " + digitSum(123));
    }

    /**
     * Returns the sum of the decimal digits of {@code n}. Negative numbers are
     * treated by their absolute value, so {@code digitSum(-123) == 6}.
     *
     * @param n any int
     * @return the sum of its decimal digits
     */
    public static int digitSum(int n) {
        int sum = 0;
        if (n<0){
            n = -n;
        }
        int decimal = 10;
        int det = (int) (n/decimal);
        int digit = 1;
        while (det != 0){
            digit ++;
            decimal = decimal * 10;
            det = (int) (n/decimal);
        }
        int i = digit-1;
        while (n>0 && i >= 0){
            int num = (int) (n/Math.pow(10, i));
            sum += num;
            n -= num*((int) (Math.pow(10, i)));
            i--;
        }
        return sum;
    }
}
