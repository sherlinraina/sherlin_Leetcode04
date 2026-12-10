class Solution {
    public int myAtoi(String s) {
        int i=0;
        int n=s.length();
        while (i<n && s.charAt(i) == ' '){
            i++;
        }
        int sign=1;
        if (i<n && s.charAt(i) == '-'){
            sign=-1;
            i++;
        }
        else if (i<n && s.charAt(i) == '+'){
            i++;
        }
        long number = 0;
        long limit = (sign == 1) ? Integer.MAX_VALUE : 2147483648L;
        while (i<n && s.charAt(i) >= '0' && s.charAt(i) <= '9'){
            int digit = s.charAt(i)-'0';
            if (number>limit/10 || (number==limit/10 && digit>limit%10)){
                return (sign==1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            number = number*10+digit;
            i++;
        }
        return (int)(number*sign);
    }
}