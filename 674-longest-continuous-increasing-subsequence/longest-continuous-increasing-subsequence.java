class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int max=1;
        for(int i=0;i<nums.length-1;i++){
            int count=1; 
            for(int j=i+1;j<nums.length;j++){
                if(nums[j-1]<nums[j]){
                    count++;
                    max=Math.max(count,max);
                }
                else{
                    count=1;
                    break;
                }
            }
        }
        return max;
    }
}