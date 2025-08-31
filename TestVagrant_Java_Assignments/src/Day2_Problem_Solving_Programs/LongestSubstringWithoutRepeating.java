import java.util.HashSet;

public class LongestSubstringWithoutRepeating {

    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int left = 0;
        HashSet<Character> seen = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            // Shrink the window until the character is unique
            while (seen.contains(currentChar)) {
                seen.remove(s.charAt(left));
                left++;
            }

            seen.add(currentChar);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String input1 = "ABCBC";
        String input2 = "AAA";

        System.out.println("Input: " + input1 + " → Output: " + lengthOfLongestSubstring(input1)); // Output: 3
        System.out.println("Input: " + input2 + " → Output: " + lengthOfLongestSubstring(input2)); // Output: 1
    }
}
