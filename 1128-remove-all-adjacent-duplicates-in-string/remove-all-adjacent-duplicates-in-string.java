class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> dq = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(!dq.isEmpty() && dq.peek()==ch){
                dq.pop();
            }else{
            dq.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : dq){
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}