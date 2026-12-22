class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack=new Stack<>();
        for(String op:operations){
            if(op.equals("+")){
                int a=0;
                int b=0;
                if(!stack.isEmpty()) a=stack.pop();
                if(!stack.isEmpty()) b=stack.peek();
                stack.push(a);
                stack.push(a+b);
            }
            else if(op.equals("D")){
                int a=0;
                if(!stack.isEmpty()) a=stack.peek();
                stack.push(a*2);
            }
            else if(op.equals("C")){
                if(!stack.isEmpty()) stack.pop();
            }
            else{
                int a=Integer.parseInt(op);
                stack.push(a);
            }
        }
        int res=0;
        while(!stack.isEmpty()){
            res+=stack.pop();
        }
        return res;
    }
}