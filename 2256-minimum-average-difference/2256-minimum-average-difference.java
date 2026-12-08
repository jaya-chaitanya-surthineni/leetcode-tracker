class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long tsum=0,lsum=0,rsum=0;
        for(int i:nums)tsum+=i;
        int idx=-1,min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            lsum+=nums[i];
            rsum=tsum-lsum;
            int lcount=i+1;
            int rcount=n-lcount;
            long leftavg=lsum/(lcount);
            long rightavg=(rcount==0)?0:rsum/rcount;
            int dif=(int)Math.abs(leftavg-rightavg);
            if(dif<min){
                min=dif;
                idx=i;
            }
        }
        return idx;
    }
}