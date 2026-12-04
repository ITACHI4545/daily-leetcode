class Solution {
    public int partitionString(String s) {
        int n = s.length();
        int[] lastseen = new int[26];
        Arrays.fill(lastseen,-1);
        int count = 0;
        int start = 0;
        for(int i = 0;i<n;i++){
            char ch = s.charAt(i);
            if(lastseen[ch-'a']>=start){
                count++;
                start = i;
            }
            lastseen[ch-'a']=i;
        }
        return 1+count;
    }
}