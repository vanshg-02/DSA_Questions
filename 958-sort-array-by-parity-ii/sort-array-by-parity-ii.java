class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int[] even=new int[nums.length/2];
        int[] odd=new int[nums.length/2];
        int j=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                even[j]=nums[i];
                j++;
            }
            else{
                odd[k]=nums[i];
                k++;
            }
        }
        j=0;
        k=0;
        for(int i=0;i<nums.length-1;i+=2){
            nums[i]=even[j];
            nums[i+1]=odd[k];
            j++;
            k++;
        }
        return nums;
    }
}