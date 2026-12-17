class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int res=3;
        int len=2;
        for(int i=2;i<n;i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                len++;
            }
            else{
                len=2;
            }
            res=Math.max(res,Math.min(len+1,n));
        }
  //case 2
  for(int i=1;i<n-1;i++){
    int diff=nums[i+1]-nums[i-1];
    if(diff%2!=0)continue;
    diff/=2;
    if(nums[i]-nums[i-1]==diff)continue;
    int left=1,right=1;
    for(int j=i-1;j>0;j--){
        if(nums[j]-nums[j-1]!=diff)break;
        left++;
    }
    for(int j=i+1;j<n-1;j++){
        if(nums[j+1]-nums[j]!=diff)break;
        right++;
    }
    res=Math.max(res,left+right+1);
  }
  return res;
    }
}