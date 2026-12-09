class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt = 0;
        int maxi = 0;
        for(int i : nums){
            if(i==1){
                cnt+=1;
            }
            else{
                cnt = 0;
            }
            if(cnt>maxi){
                maxi+=1;
            }
        }
        return maxi;
    }
}