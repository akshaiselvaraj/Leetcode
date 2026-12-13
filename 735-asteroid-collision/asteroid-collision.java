class Solution {
    public int[] asteroidCollision(int[] a) {
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i : a){
            boolean isAlive = true;
            while(!dq.isEmpty() && dq.peek()>0 && i<0 && dq.peek()<Math.abs(i)){
                dq.pop();
            }
            if(!dq.isEmpty() && dq.peek()>0 && i<0 && dq.peek()== Math.abs(i)){
                dq.pop();
                isAlive = false;
            }
            if(!dq.isEmpty() && dq.peek()>0 && i<0 && dq.peek()>Math.abs(i)){
                isAlive = false;
            }
            if(isAlive){
                dq.push(i);
            }
        }
        int[] ans = new int[dq.size()];
        for(int j = dq.size()-1; j>=0; j--){
            ans[j]=dq.pop();
        } 
        return ans;
    }
}