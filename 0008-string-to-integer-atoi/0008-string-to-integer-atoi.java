class Solution {
    public int myAtoi(String s) {
        if (s.length() == 0){
            return 0;
        }
        char[] array = s.toCharArray();
        int i = 0, sign = 1;
        long sum = 0;
        char cur = array[i];
        while (cur == ' '){
            i++;
            if (i == array.length){
                return 0;
            }
            cur = array[i];
        }
        if (cur == '-'){
            i++;
            sign = -1;
        } else if (cur == '+'){
            i++;
        }
        for (; i < array.length; i++){
            cur = array[i];
            if (cur < '0' || cur > '9'){
                return (int) (sign * sum);
            } else {
                sum *= 10;
                sum += cur -'0';
                if (sign * sum > Integer.MAX_VALUE){
                    return Integer.MAX_VALUE;
                } else if (sign * sum < Integer.MIN_VALUE){
                    return Integer.MIN_VALUE;
                }

            }
        }
        return (int) (sign * sum);
    }
}