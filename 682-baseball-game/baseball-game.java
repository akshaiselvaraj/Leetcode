class Solution {
    public int calPoints(String[] ops) {
        Deque<Integer> st = new ArrayDeque<>();

        for(String ch : ops){
            if(ch.equals("+")){
                int x = st.pop();
                int y = st.pop();
                int s = x+y;
                st.push(y);
                st.push(x);
                st.push(s);
            }
            else if(ch.equals("D")){
                int x = st.pop();
                int m = 2*x;
                st.push(x);
                st.push(m);
            }
            else if(ch.equals("C")){
                st.pop();
            }
            else{
                st.push(Integer.parseInt(ch));
            }
        }
        int sum = 0;
        for(int i : st){
            sum+=i;
        }
        return sum;
    }
}