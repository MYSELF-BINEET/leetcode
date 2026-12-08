class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cnt1=0,cnt2=0;
        int ele1=Integer.MIN_VALUE,ele2=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(cnt1==0 && ele2!=nums[i]){
                cnt1++;
                ele1=nums[i];
            }else if(cnt2==0 && ele1!=nums[i]){
                cnt2++;
                ele2=nums[i];
            }else if(ele1==nums[i]){
                cnt1++;
            }else if(ele2==nums[i]){
                cnt2++;
            }else{
                cnt1--;
                cnt2--;
            }
        }

        cnt1=0;cnt2=0;
        for(int num:nums){
            if(num==ele1)cnt1++;
            if(num==ele2)cnt2++;
        }

        List<Integer> list=new ArrayList<>();
        if(cnt1>nums.length/3) list.add(ele1);
        if(cnt2>nums.length/3) list.add(ele2);

        return list;
    }
}