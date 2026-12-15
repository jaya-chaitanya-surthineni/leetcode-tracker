class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        List<int[]>al = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    int startrow=i;
                    int startcol=j;
                    int endrow=i;
                    int endcol=j;
                while(endcol+1<n && land[startrow][endcol+1]==1){
                    endcol++;
                }
                while(endrow+1<m && land[endrow+1][startcol]==1){
                    endrow++;
                }
                
                al.add(new int[]{startrow,startcol,endrow,endcol});
                for(int k=startrow;k<=endrow;k++){
                    for(int l=startcol;l<=endcol;l++){
                        land[k][l]=0;
                    }
                }}
            }
        }
        return al.toArray(new int[al.size()][]);
    }
}