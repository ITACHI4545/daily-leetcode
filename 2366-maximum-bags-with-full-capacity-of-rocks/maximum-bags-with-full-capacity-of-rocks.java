class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int[] req = new int[capacity.length];
        for(int i = 0;i<req.length;i++){
            req[i] = capacity[i]-rocks[i];
        }
        Arrays.sort(req);
        int count = 0;
        for(int i = 0;i<req.length;i++){
            if(req[i]==0) count++;
            else{
                if(additionalRocks>=req[i]){
                    additionalRocks-=req[i];
                    count++;
                }else break;
            }
        }
        return count;
    }
}