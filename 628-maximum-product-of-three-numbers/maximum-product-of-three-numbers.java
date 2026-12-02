class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int a=nums[0];
        int b=nums[1];
        int c=nums[n-1];
        int d=nums[n-2];
        int e=nums[n-3];
        int max=0;
        int product=1;
        product=c*d*e;
        max=product;
        product=1;
        product=a*b*c;
        max=Math.max(max,product);
        return max;
    }
}