class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int xor=0,xor1=0;

        for(int i=0;i<=n;i++){
            xor=xor^i;
        }

        for(int i=0;i<n;i++){
            xor1=xor1^nums[i];
        }

        return xor^xor1;
    }
}