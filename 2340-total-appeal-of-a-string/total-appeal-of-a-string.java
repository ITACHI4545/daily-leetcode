class Solution {
    public long appealSum(String s) {
        int[] lastseen = new int[26];
        Arrays.fill(lastseen,-1);
        long res = 0;
        for(int i = 0;i<s.length();i++){
            int idx = s.charAt(i)-'a';
            int lastidx = lastseen[idx];
            res += (long)(i-lastidx) * (s.length()-i);
            lastseen[idx]=i;
        }
        return res;
    }
}