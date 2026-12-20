class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1;
        int high=max(nums);
        int idx=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            int result=sum(nums,mid);

            if(result<=threshold){
                idx=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return idx;
    }

    private int max(int[] nums){
        int idx=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>idx){
                idx=nums[i];
            }
        }

        return idx;
    }

    private int sum(int[] nums,int mid){
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=(int)Math.ceil((double)nums[i]/mid);
        }

        return sum;
    }
}