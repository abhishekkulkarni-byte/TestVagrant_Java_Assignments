// IncrementLargeInteger.java
// Program to increment a large integer represented as an array of digits.

import java.util.Arrays;

public class IncrementLargeInteger {
  
    public static int[] plusOne(int[] digits) {
        int n = digits.length;
        // Traverse from the last digit backwards
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++; // Simple increment with no carry
                return digits;
            }
            digits[i] = 0; // Set to 0 and continue loop to propagate carry
        }
        // If all digits were 9, we need an extra digit at the front
        int[] result = new int[n + 1];
        result[0] = 1; // The rest are already 0
        return result;
    }

    // Example usage
    public static void main(String[] args) {
        int[] digits = {1, 2, 3};
        int[] result = plusOne(digits);
        System.out.println("Output: " + Arrays.toString(result)); // Output: [1, 2, 4]

        int[] digits2 = {9, 9, 9};
        int[] result2 = plusOne(digits2);
        System.out.println("Output: " + Arrays.toString(result2)); // Output: [1, 0, 0, 0]
    }
}