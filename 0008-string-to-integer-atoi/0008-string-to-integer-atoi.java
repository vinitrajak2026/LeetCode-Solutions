class Solution {
    public int myAtoi(String s) {
        int i=0;
        int n=s.length();
        while(i<n && s.charAt(i)==' '){
            i++;
        }
        int sign=1;
        if(i<n && s.charAt(i)=='-'){
            sign=-1;
            i++;
        }
        else if(i<n&& s.charAt(i) =='+'){
            sign=1;
            i++;
        }
        //cnv dig to no
        long res=0;
        long limit=(sign==1)? 2147483647L : 2147483648L;
        while(i<n && s.charAt(i)>='0'&& s.charAt(i) <='9'){
            int digit=s.charAt(i)-'0';
            if(res>(limit-digit)/10){
                return (sign==1)? Integer.MAX_VALUE:Integer.MIN_VALUE;
            }
            res=res*10+digit;
            i++;
        }
        return(int)(res*sign);

    }
}