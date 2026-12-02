class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer> l=new ArrayList<>();
            for(int j=0;j<=i;j++){
                int result=nCr(i,j);
                l.add(result);
            }
            list.add(l);
        }

        return list;
    }

    private int nCr(int n,int r){
        int result=1;

        for(int i=0;i<r;i++){
            result=result*(n-i);
            result=result/(i+1);
        }

        return result;
    }
}