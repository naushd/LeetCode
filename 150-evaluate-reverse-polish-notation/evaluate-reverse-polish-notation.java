class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();

        for(String s : tokens){

            if(s.equals("+") || s.equals("-") || s.equals("/") || s.equals("*")){
                int b = Integer.parseInt(stack.pop());
                int a = Integer.parseInt(stack.pop());
                a = s.equals("+") ?  a + b : a;
                a = s.equals("-") ?  a - b : a;
                a = s.equals("/") ?  a / b : a;
                a = s.equals("*") ?  a * b : a;
                stack.push(String.valueOf(a));
            }else{
                stack.push(s);
            }
        }
        return new Integer(stack.peek());
    }
}