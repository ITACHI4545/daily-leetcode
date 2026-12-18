class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        HashSet<Integer> set = new HashSet<>();
        int count = 0;
        int sum = 0;
        for(int num : banned){
            set.add(num);
        }
        for(int i = 1;i<=n;i++){
            if(set.contains(i)) continue;
            if(sum+i<=maxSum){
                sum += i;
                count++;
            }
            else break;
        }
        return count;
    }
}