class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int mod = 1000000007;
        int[] nse = new int[n];
        int[] pse = new int[n];

        Deque<Integer> st = new ArrayDeque();
        for(int i = 0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                pse[i] = -1;
            }else{
                pse[i] = st.peek();
            }
            st.push(i);
        }

        st.clear();

        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long sum = 0;
        for(int i = 0; i<n; i++){
            long left = i-pse[i];
            long right = nse[i] - i;
            long contribution = arr[i]*left*right;
            sum = (sum+contribution)%mod;
        }
        return (int) sum;
    }
}