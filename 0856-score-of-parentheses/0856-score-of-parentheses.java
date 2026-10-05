import java.util.*;

class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(0);
            } else {
                int v = stack.pop();
                int score = Math.max(2 * v, 1);
                int top = stack.pop();
                stack.push(top + score);
            }
        }
        return stack.pop();
    }
}