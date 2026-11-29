class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;

        rotating(nums,0,n-k-1);
        rotating(nums,n-k,n-1);
        rotating(nums,0,n-1);
    }

    private void rotating(int[] nums,int left,int right){
        while(left<right){
            int k=nums[left];
            nums[left]=nums[right];
            nums[right]=k;
            left++;
            right--;
        }
    }
}