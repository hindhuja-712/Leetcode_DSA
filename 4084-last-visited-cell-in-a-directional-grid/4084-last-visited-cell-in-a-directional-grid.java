class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean [][] visit=new boolean [m][n];
        int r=0;
        int c=0;
        visit[r][c]=true;
        while(true)
        {
            int nr=r;
            int nc=c;
            if(grid[r][c]=='L')nc--;
            else if(grid[r][c]=='R')nc++;
            else if(grid[r][c]=='D')nr++;
            else if(grid[r][c]=='U')nr--;
            if(nr<0 ||nr>=m ||nc>=n||nc<0)
            break;
            if(visit[nr][nc])
            break;
            r=nr;
            c=nc;
            visit[r][c]=true;
        }
        return new int[]{r,c};
    }
}