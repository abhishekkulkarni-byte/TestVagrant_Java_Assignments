import java.util.HashMap;
import java.util.HashSet;

public class SmallestDistinctWindow {

    public static int smallestWindowLength(String str) {
        if (str == null || str.length() == 0) return 0;

        // Step 1: Find total number of distinct characters
        HashSet<Character> uniqueChars = new HashSet<>();
        for (char ch : str.toCharArray()) {
            uniqueChars.add(ch);
        }
        int required = uniqueChars.size();

        // Step 2: Sliding window to find smallest substring with all distinct characters
        HashMap<Character, Integer> windowCount = new HashMap<>();
        int minLength = Integer.MAX_VALUE;
        int left = 0, count = 0;

        for (int right = 0; right < str.length(); right++) {
            char ch = str.charAt(right);
            windowCount.put(ch, windowCount.getOrDefault(ch, 0) + 1);

            // Count only when character appears for the first time in window
            if (windowCount.get(ch) == 1) {
                count++;
            }

            // Shrink window from left if all distinct characters are found
            while (count == required) {
                minLength = Math.min(minLength, right - left + 1);

                char leftChar = str.charAt(left);
                windowCount.put(leftChar, windowCount.get(leftChar) - 1);
                if (windowCount.get(leftChar) == 0) {
                    count--;
                }
                left++;
            }
        }

        return minLength;
    }

    public static void main(String[] args) {
        String input1 = "abca";
        String input2 = "aaaa";
        String input3 = "aabcbcdbca";

        System.out.println("Input: " + input1 + " → Output: " + smallestWindowLength(input1)); // Output: 4
        System.out.println("Input: " + input2 + " → Output: " + smallestWindowLength(input2)); // Output: 1
        System.out.println("Input: " + input3 + " → Output: " + smallestWindowLength(input3)); // Output: 4
    }
}
