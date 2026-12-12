class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max1 = 0;
        long max2 = 0;

        for(int i: nums){
            long val = Math.abs((long) i);
            if(max1 <= val){
                max2 = max1;
                max1 = val;
            }
            else if(val > max2){
                max2 = val;
            }
        }
        long ans  = (long)max1 * max2 * 100000L;
        return ans;
    }
}