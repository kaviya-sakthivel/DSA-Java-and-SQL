import java.util.*;

class Solution {
    public int calculate(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder res = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == ' ') {
                continue;
            }

            if (Character.isDigit(ch)) {
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    res.append(s.charAt(i));
                    i++;
                }
                res.append(' '); 
                i--;
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    res.append(stack.pop()).append(' ');
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                while (!stack.isEmpty() && stack.peek() != '(' && prec(stack.peek()) >= prec(ch)) {
                    res.append(stack.pop()).append(' ');
                }
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            res.append(stack.pop()).append(' ');
        }

        return evalPostfix(res.toString());
    }

    private int prec(char ch) {
        if (ch == '*' || ch == '/') return 2;
        if (ch == '+' || ch == '-') return 1;
        return 0;
    }
    private int evalPostfix(String postfix) {
        Stack<Integer> evalStack = new Stack<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int b = evalStack.pop();
                int a = evalStack.pop();
                if (token.equals("+")) evalStack.push(a + b);
                else if (token.equals("-")) evalStack.push(a - b);
                else if (token.equals("*")) evalStack.push(a * b);
                else evalStack.push(a / b);
            } else if (!token.isEmpty()) {
                evalStack.push(Integer.parseInt(token));
            }
        }

        return evalStack.pop();
    }
}