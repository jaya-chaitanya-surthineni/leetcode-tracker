class Solution {
    public int fib(int n) {
    //  if(n==0)return 0;
    //  if(n==1)return 1;
    //  return fib(n-1)+fib(n-2);
    if(n<2){
        return n;
    }
    int prev1=0,prev2=1;
    for(int i=2;i<=n;i++){
        int cur=prev1+prev2;
        prev1=prev2;
        prev2=cur;
    }
    return prev2;
    }
}