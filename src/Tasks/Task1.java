package Tasks;
import Stack.Stack;

public class Task1 {
    public static boolean isNumber(String token){
        if (token.isEmpty()){
            return false;
        }

        int start = 0;

        if (token.charAt(0) == '-' && token.length() > 1){
            start = 1;
        }

        for (int i = start; i < token.length(); i++) {
            if (!Character.isDigit(token.charAt(i))){
                return false;
            }
        }

        return true;
    }

    public static int evaluate(String expression){
        String[] tokens = expression.split(" ");
        Stack stack = new Stack();
        for (String token:tokens){
            if (isNumber(token)){
                stack.push(Integer.parseInt(token));
            }else{
                if (stack.getSize() < 2){
                    throw new IllegalArgumentException("Incorrect expression");
                }
                int b = stack.pop();
                int a = stack.pop();
                if (token.equals("+")){
                    stack.push(a + b);
                } else if (token.equals("-")) {
                    stack.push(a - b);
                } else if (token.equals("*")) {
                    stack.push(a * b);
                } else if (token.equals("/")) {
                    if (b == 0){
                        throw new IllegalArgumentException("division on zero");
                    }
                    stack.push(a / b);
                }else {
                    throw new IllegalArgumentException("Unknown character");
                }
            }
        }

        if (stack.getSize() != 1){
            throw new IllegalArgumentException("Incorrect expression");
        }
        return stack.pop();
    }
}
