class Solution {
     public static int evalRPN(String[] tokens) {
        Deque<String> stringDeque = new ArrayDeque<>();

        for(String str : tokens) {
            if(str.equals("*") || str.equals("+") || str.equals("-") || str.equals("/")) {
                //get the operation and do it on the previous two numbers
                int result;
                int a = Integer.valueOf(stringDeque.pop());
                int b = Integer.valueOf(stringDeque.pop());

                result = switch (str) {
                    case "*" -> (a * b);
                    case "+" -> (a + b);
                    case "-" -> (b - a);
                    default -> b / a;
                };
                stringDeque.push(String.valueOf(result));
            } else {
                stringDeque.push(str);
            }
        }

        return Integer.valueOf(stringDeque.pop());
    }
}
