class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int current_count=0,max_count=0;
        for(int j=0;j<n;j++){
            if(nums[j]==1){
                current_count++;
            }else{
                max_count=Math.max(max_count,current_count);
                current_count=0;

            }
        }
        return Math.max(current_count,max_count);
    }
}