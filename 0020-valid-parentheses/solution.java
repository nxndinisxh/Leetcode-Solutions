class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        int  n=s.length();
        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{') 
                stack.push(ch);
            else {
                if(!stack.isEmpty()) {
                    char top = stack.peek();
                    if(top == '(' && ch == ')')
                        stack.pop();
                    else if(top == '{' && ch == '}')
                        stack.pop();
                    else if(top == '[' && ch == ']')
                        stack.pop();
                    else return false;
                } else return false;
            }
        }

        return stack.isEmpty();
    }   
}
