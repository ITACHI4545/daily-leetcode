class Solution {
    public int numRescueBoats(int[] nums, int limit) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 0,j=n-1;
        int ans = 0;
        while(i<=j){
            int sum = nums[i]+nums[j];
            if(sum>limit){
                ans++;
                j--;
            }else{
                ans++;
                i++;
                j--;
            }
        }
        return ans;
    }
}