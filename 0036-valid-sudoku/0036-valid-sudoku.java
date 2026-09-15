class Solution {
    public boolean isValidSudoku(char[][] b) {
        int r=b.length;
        boolean [][] row=new boolean [9][9];
        boolean [][] col=new boolean [9][9];
        boolean [][] box=new boolean [9][9];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<b[i].length;j++)
            {
                if(b[i][j]=='.')
                continue;
                char ch=b[i][j];
                int a=ch-'1';
                int num=((i/3)*3)+(j/3);
                if(row[i][a]||col[j][a]||box[num][a])
                return false;
                row[i][a]=true;
                col[j][a]=true;
                box[num][a]=true;
            }
        }
    return true;
    }
}