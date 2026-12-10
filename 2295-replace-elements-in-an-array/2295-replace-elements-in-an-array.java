class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        // for(int i=0;i<n;i++){
        //     boolean change = false;
        //     for(int j=0;j<m;j++){
        //         if(nums[i] == operations[j][0]){
        //             nums[i] = operations[j][1];
        //             change = false;
        //         }
        //         if(change) break;
        //     }
        // }
        // return nums;

        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i], i);
        }

        for(int i=0;i<m;i++){
            int nval = operations[i][1];
            int oldval = operations[i][0];

            int index = map.get(oldval);
            nums[index] = nval;
            map.remove(oldval);
            map.put(nums[index], index);
        }
        return nums;
    }
}