class Solution {
    public int minimumBuckets(String hamsters) {
        int i=0;int c=0,n=hamsters.length();
       char []hamsterss=hamsters.toCharArray();
        while(i<n){
            if(hamsterss[i]=='H'){
                if(i+1<n && hamsterss[i+1]=='.'){
                    c++;
                    i+=3;
                }
               else  if(i-1>=0 && hamsterss[i-1]=='.'){
                    c++;
                    i+=1;
                }else{
                    return -1;
                }
            }
            else{
                i++;
            }
        }
        return c;
    }
}