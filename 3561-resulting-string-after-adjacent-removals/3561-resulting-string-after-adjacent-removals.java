class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder(s);

        int i = 0;

        while (i<sb.length()-1){
         int d=Math.abs(sb.charAt(i)-sb.charAt(i+1));
            if (d==1||d==25) {
                sb.delete(i,i+2);
                i=Math.max(0,i-1);
            } else {
                i++;
            }
        }

        return sb.toString();
    }
}