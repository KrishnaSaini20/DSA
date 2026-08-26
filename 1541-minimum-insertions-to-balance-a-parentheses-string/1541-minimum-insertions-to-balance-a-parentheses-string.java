class Solution {
    public int minInsertions(String s) {
        Stack<Character> stack = new Stack<>();
        int insertions = 0;
        int i =0;
        while(i<s.length()){
            char ch = s.charAt(i);
            if(ch=='('){
                stack.push(ch);
                i++;
            }
            else{
                if(i+1<s.length()&&s.charAt(i+1)==')'){
                    if(!stack.isEmpty()){
                        stack.pop();
                    }
                    else{
                        insertions++;
                    }
                    i+=2;
                } else{
                    if (!stack.isEmpty()) {
                        stack.pop(); 
                        insertions++; 
                    }
                    else{
                        insertions +=2;
                    }
                    i++;
                }
            }
        }
        insertions += stack.size()*2;
        return insertions;
    }

}