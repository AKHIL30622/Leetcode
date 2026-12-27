class Solution {
    public String getHappyString(int n, int k) {
        return solve("",n,new int[]{k});
}
    public String solve(String s,int n,int[] k) {
        if (s.length() == n) {
            k[0]--;
            return k[0]==0?s:"";
}
        for (char ch='a';ch<='c';ch++) {
            if (s.length()==0||
                s.charAt(s.length()-1)!=ch) {
                String ans=solve(s+ch,n,k);
                if (!ans.equals("")) {
                    return ans;
                }
            }
        }
        return "";
    }
}