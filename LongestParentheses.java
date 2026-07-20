/* Given a string containing just the characters '(' and ')', return the length of the longest valid (well-formed) parentheses substring.
Example 1:Input: s = "(()"Output: 2Explanation: The longest valid parentheses substring is "()".
Example 2:Input: s = ")()())"Output: 4Explanation: The longest valid parentheses substring is "()()".
Example 3:Input: s = ""Output: 0
Constraints:
0 <= s.l */



import java.util.*;

public class LongestParentheses {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.longestValidParentheses("(()"));      
        System.out.println(sol.longestValidParentheses(")()())"));   
        System.out.println(sol.longestValidParentheses(""));         
    }
}