class Solution {
    public int majorityElement(int[] nums) {
        int cnt = 0;
        int ele = 0;
        for(int i = 0;i<nums.length;i++){
            if(cnt == 0){
                cnt++;
                ele = nums[i];
            }
            else if(nums[i]==ele){
                cnt++;
            }
            else{
                cnt--;
            }
        }
        int c = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == ele){
                c++;
            }
        }
        if(c>nums.length/2){
            return ele;
        }
        else{
            return -1;
        }
    }
}