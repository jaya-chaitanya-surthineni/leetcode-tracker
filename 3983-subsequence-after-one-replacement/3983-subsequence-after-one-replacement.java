class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int i=0,j=0;
       for(int k=0;k<t.length();k++){
        if(j<s.length()&& s.charAt(j)==t.charAt(k)){
            j++;
        }
        j=Math.max(j,i+1);
        if(i<s.length()&& s.charAt(i)==t.charAt(k)){
            i++;
        }
       }
       return j>=s.length();
    }
}