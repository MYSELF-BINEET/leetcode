class Solution {
    public void reverse(int[] nums,int n){
         int left = n;
        int right = nums.length - 1;

        while (left < right) {
            // Swap elements
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public void swap(int[] nums,int f,int l){
        int temp=nums[f];
        nums[f]=nums[l];
        nums[l]=temp;
    }
    public void nextPermutation(int[] nums) {
        int index=0;
        int swapIndex=0;
        for(int i=nums.length-1;i>=1;i--){
            if(nums[i]>nums[i-1]){
                index=i;
                break;
            }
        }

        if(index!=0){
            for(int i=nums.length-1;i>=0;i--){
                if(nums[i]>nums[index-1]){
                    swapIndex=i;
                    break;
                }
            }
            swap(nums,index-1,swapIndex);
            reverse(nums,index);
        }else{
            reverse(nums,0);
        }

        
    }
}