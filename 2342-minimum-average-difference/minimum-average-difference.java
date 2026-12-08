class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        long ans = Long.MAX_VALUE;
        int res = 0;
        for(int num : nums){
            totalSum += num;
        }
        long ls = 0;
        long rs = 0;
        int n1 = 0;
        int n2 = 0;
        long avg = 0;
        for(int i = 0;i<n;i++){
            ls += nums[i];
            rs = totalSum - ls;
            n1 = i+1;
            n2 = n-n1;
            avg = Math.abs((ls/n1)-(n2==0?0:rs/n2));
            if(avg<ans){
                ans = avg;
                res = i;
            }
        }
        return res;
    }
}