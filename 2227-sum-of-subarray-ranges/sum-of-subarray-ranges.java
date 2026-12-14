class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        int[] pse = new int[n];
        int[] nse = new int[n];
        int[] pge = new int[n];
        int[] nge = new int[n];

        Deque<Integer> st = new ArrayDeque<>();
        for(int i = 0; i<n; i++){
            while(!st.isEmpty() && nums[st.peek()]>= nums[i]){
                st.pop();
            }
            pse[i] = st.isEmpty() ? -1:st.peek();
            st.push(i);
        }
        
        st.clear();

        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]){
                st.pop();
            }
            nse[i] = st.isEmpty() ? n:st.peek();
            st.push(i);
        }

        st.clear();
        for(int i = 0; i<n; i++){
            while(!st.isEmpty() && nums[st.peek()]<= nums[i]){
                st.pop();
            }
            pge[i] = st.isEmpty() ? -1:st.peek();
            st.push(i);
        }

        st.clear();

        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && nums[st.peek()] < nums[i]){
                st.pop();
            }
            nge[i] = st.isEmpty() ? n:st.peek();
            st.push(i);
        }

        for(int i = 0; i<n; i++){
            long leftMax = i - pge[i];
            long rightMax = nge[i] - i;

            sumMax += (long) nums[i]*leftMax*rightMax;

            long leftMin = i - pse[i];
            long rightMin = nse[i] - i;

            sumMin += (long) nums[i]*leftMin*rightMin;
        }

        return sumMax - sumMin;
    }
}