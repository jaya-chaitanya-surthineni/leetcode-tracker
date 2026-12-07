class Solution {
    //sort and find median then subtract each from median
    public int minMoves2(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int median=nums[n/2];
        int c=0;
        for(int i:nums){
            c+=Math.abs(i-median);
        }
        return c;
    }
}