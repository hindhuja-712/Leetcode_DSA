class Solution {
    public int numIslands(char[][] grid) {
        int count=0;
        int [] dr={-1,1,0,0};
        int [] dc={0,0,-1,1};
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[i].length;j++)
            {
                if(grid[i][j]=='1')
                {
                    count++;
                    Queue<int[]>q=new LinkedList<>();
                    q.offer(new int[]{i,j});
                    grid[i][j]='0';
                    while(!q.isEmpty())
                    {
                        int [] cell=q.poll();
                        int r=cell[0];
                        int c=cell[1];
                        for(int k=0;k<4;k++)
                        {
                            int nr=r+dr[k];
                            int nc=c+dc[k];
                            if(nr>=0&&nr<grid.length&&nc>=0&&nc<grid[i].length&&grid[nr][nc]=='1')
                            {
                                q.offer(new int []{nr,nc});
                                grid[nr][nc]='0';
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}