import java.util.Stack;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); // Base for valid substring
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(i);
            } else {
                stack.pop(); // Try to match with previous '('
                if (stack.isEmpty()) {
                    stack.push(i); // Reset base if no match
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String input1 = "((()";
        String input2 = ")()())";

        System.out.println("Input: " + input1 + " → Output: " + longestValidParentheses(input1)); // Output: 2
        System.out.println("Input: " + input2 + " → Output: " + longestValidParentheses(input2)); // Output: 4
    }
}
