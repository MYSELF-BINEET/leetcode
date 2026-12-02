class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int rs=0,cs=0,re=matrix.length-1,ce=matrix[0].length-1;
        List<Integer> list=new ArrayList<>();

        while(rs<=re && cs<=ce){
            for(int i=cs;i<=ce;i++){
                list.add(matrix[rs][i]);
            }

            rs++;

            for(int i=rs;i<=re;i++){
                list.add(matrix[i][ce]);
            }

            ce--;

            if(re>=rs){
                for(int i=ce;i>=cs;i--){
                    list.add(matrix[re][i]);
                }
            }

            re--;

            if(ce>=cs){
                for(int i=re;i>=rs;i--){
                    list.add(matrix[i][cs]);
                }
            }

            cs++;
        }

        return list;
    }
}