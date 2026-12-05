class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        for(int i=0;i<n;i++){
            for(int j=i;j<m;j++){
                int k=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=k;
            }
        }

        for(int i[]:matrix){
            rotate(i);
        }
    }

    private void rotate(int[] arr){
        int i=0,j=arr.length-1;

        while(i<=j){
            int k=arr[i];
            arr[i]=arr[j];
            arr[j]=k;
            i++;
            j--;
        }
    }

    
}