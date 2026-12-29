class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans  = new ArrayList<>();

        int j = 0;
        for(int i=1;i<=n;i++){
            ans.add("Push");
            if(i == target[j]){
                j++;
            }
            else{
                ans.add("Pop");
            }
            if(j == target.length){
                break;
            }
        }
        return ans;
    }
}