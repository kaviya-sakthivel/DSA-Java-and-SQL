class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String t : tokens) {
            switch (t) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    int subRight = stack.pop();
                    int subLeft = stack.pop();
                    stack.push(subLeft - subRight);
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    int divRight = stack.pop();
                    int divLeft = stack.pop();
                
                    stack.push(divLeft / divRight);
                    break;
                default:
                    stack.push(Integer.parseInt(t));
                    break;
            }
        }

        return stack.pop();
    }
}