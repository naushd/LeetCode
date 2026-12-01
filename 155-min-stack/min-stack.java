
public class MinStack{
    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    MinStack(){
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    void push(int value){
        stack.push(value);
        if(minStack.isEmpty() || value <= minStack.peek()){
            minStack.push(value);
        }
    }

    void pop(){
        if(stack.peek().equals(minStack.peek())){
            minStack.pop();
        }
        stack.pop();
    }

    int top(){
        return stack.peek();
    }
    int getMin(){
        return minStack.peek();
    }


}