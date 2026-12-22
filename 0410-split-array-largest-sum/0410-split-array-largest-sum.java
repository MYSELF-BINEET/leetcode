class Solution {
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int low=max(nums,n);
        int high=sum(nums,n);
        int traker=0;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(nums,mid,k)){
                traker=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return traker;
    }

    private int max(int[] nums,int n){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
        }

        return max;
    }

    private int sum(int[] nums,int n){
        int total=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }

        return total;
    }

    private boolean isPossible(int[] nums, int mid, int k){
        int cnt = 1;
        int record = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > mid) return false; // can't split if an element is larger than mid
            if (record + nums[i] > mid) {
                cnt++;              // need a new subarray
                record = nums[i];   // start new subarray
            } else {
                record += nums[i];  // accumulate sum
            }
        }

        return cnt <= k; // check if k splits are sufficient
    }

}