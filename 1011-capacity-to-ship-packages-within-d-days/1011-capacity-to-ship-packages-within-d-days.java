class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=max(weights);
        int high=sum(weights);
        int res=0;

        while(low<=high){
            int mid=low+(high-low)/2;

            if(possible(weights,days,mid)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return low;
    }

    private int max(int[] weights){
        int max=0;
        for(int i=0;i<weights.length;i++){
            if(weights[i]>max){
                max=weights[i];
            }
        }

        return max;
    }

    private boolean possible(int[] weights,int days,int mid){
        int load=0;
        int day=0;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>mid){
                day=day+1;
                load=weights[i];
            }else{
                load+=weights[i];
            }
        }
        day++;
        return day<=days;
    }

    private int sum(int[] weights){
        int result=0;

        for(int i=0;i<weights.length;i++){
            result=result+weights[i];
        }

        return result;
    }
}