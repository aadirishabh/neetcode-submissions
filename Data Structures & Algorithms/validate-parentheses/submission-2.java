class Solution {
    public boolean isValid(String s) {
        Stack<Character> myStack = new Stack<>();
        for(char c : s.toCharArray()) {
            if (c == '{' || c == '[' || c == '(' ){
                myStack.push(c);
            }
            else {
                if(myStack.isEmpty()) return false;
                char stackChar = myStack.pop();
                if ((c == '}' && stackChar != '{') || (c == ']' && stackChar != '[') || (c == ')' && stackChar != '('))
                    return false;
            }
        }
        return myStack.isEmpty();
    }
}
