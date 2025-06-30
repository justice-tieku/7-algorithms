/*
        EXAMOLE 5
        ALGORITHM
        Input: A positive decimal integer n
Output: The number of binary digits in n’s binary representation

Steps:

    Set count to 1 (for the least significant bit).

    While n > 1, do:

        Increment count by 1.

        Set n to ⌊n/2⌋ (integer division).

    Return count.

    PSEUDOCODE:
    Algorithm Binary(n)
    Input: A positive integer n
    Output: Number of digits in binary representation of n

    count ← 1
    while n > 1 do
        count ← count + 1
        n ← floor(n / 2)
    end while
    return count
 */
// CODE
public class BinaryDigits {

    public static int countBinaryDigits(int n) {
        int count = 1;
        while (n > 1) {
            count++;
            n = n / 2;
        }
        return count;
    }

    public static void main(String[] args) {
        int number = 25;
        int result = countBinaryDigits(number);
        System.out.println("Number of binary digits in " + number + ": " + result);
    }
}