class Solution {
    public void setZeroes(int[][] matrix) {
        int sr=-1,sc=-1;

        int n=matrix.length,m=matrix[0].length;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    if(i==0) sr=0;
                    if(j==0) sc=0;

                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }

        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }

        if(sr==0){
            for(int i=0;i<m;i++){
                matrix[0][i]=0;
            }
        }

        if(sc==0){
            for(int i=0;i<n;i++){
                matrix[i][0]=0;
            }
        }
    }
}