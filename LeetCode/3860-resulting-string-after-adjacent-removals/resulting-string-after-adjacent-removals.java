class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (!stack.isEmpty()) {
                if(Math.abs((ch - 'a')- (stack.peek() - 'a')) == 1)stack.pop(); 
                else if((ch == 'z' && stack.peek() == 'a') || (ch == 'a' && stack.peek() == 'z'))stack.pop() ; 
                else stack.push(ch) ; 
            } else {
                stack.push(ch);
            }
        }

        StringBuilder str = new StringBuilder() ; 

        for(char ch : stack){
            str.append(ch) ; 
        }

        return str.toString() ; 
    }
}