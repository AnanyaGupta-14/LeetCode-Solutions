class Solution {
    public boolean isPalindrome(int n) {
         int b = 0;
        int m = n;

        if(n < 0) return false;

        while(n !=0){
            int a = n % 10;
            n = n / 10;
            b = b*10 + a;
        }

        if(m == b) return true;
        else return false;
    }
}