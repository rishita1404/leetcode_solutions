class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.isEmpty()){
                char top=stack.peek();
                int diff=Math.abs(ch-top);
                if(diff==1 || diff==25){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        StringBuilder res=new StringBuilder();
        while(!stack.isEmpty()){
            res.append(stack.pop());
        }
        return res.reverse().toString();
    }
}