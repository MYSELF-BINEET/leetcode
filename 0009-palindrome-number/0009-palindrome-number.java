class Solution {
    public boolean isPalindrome(int x) {
        int reverse=0;
        int y=Math.abs(x);

        while(y>0){
            int reminder=y%10;
            reverse=(reverse*10)+reminder;
            y=y/10;
        }

        if(reverse==x){
            return true;
        }

        return false;
    }
}