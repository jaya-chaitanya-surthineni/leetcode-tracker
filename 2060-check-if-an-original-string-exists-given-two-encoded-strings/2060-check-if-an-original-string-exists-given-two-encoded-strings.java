class Solution {
    static String s1;
    static String s2;
    static int n;
    static int m;
    static HashMap<String,Boolean>map;
    public boolean possiblyEquals(String s1, String s2) {
        this.s1=s1;
        this.s2=s2;
        this.n=s1.length();
        this.m=s2.length();
        this.map=new HashMap<>();
        return solve(0,0,0);
    }
    public boolean solve(int i,int j,int diff){
        if(i==n&&j==m){
            return diff==0;
        }
        String key=i + ","+ j + "," + diff;
        if(map.containsKey(key)){
            return map.get(key);
        }
        boolean res=false;
        if(i<n&&Character.isDigit(s1.charAt(i))){
            int num=0;
            for(int k=i;k<n&&Character.isDigit(s1.charAt(k))&&k-i<3;k++){
                num=num*10+(s1.charAt(k)-'0');
                if(solve(k+1,j,diff+num)){
                res=true;
                    break;
                }
            }
        }
        else if(j<m&&Character.isDigit(s2.charAt(j))){
            int num=0;
            for(int k=j;k<m&&Character.isDigit(s2.charAt(k))&&k-j<3;k++){
                num=num*10+(s2.charAt(k)-'0');
                if(solve(i,k+1,diff-num)){
                    res=true;
                    break;
                }
            }
        }
        else if (diff>0){
            if(j<m){
               res= solve(i,j+1,diff-1);
            }
        }
        else if(diff<0){
            if(i<n){
                res=solve(i+1,j,diff+1);
            }
        }
        else{
            if(i<n&&j<m&&s1.charAt(i)==s2.charAt(j)){
                res=solve(i+1,j+1,0);
            }
        }
        map.put(key,res);
        return res;
    }
}