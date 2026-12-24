class Solution {
    public int reverse(int n) {
        int b = 0;
        while(n != 0){
            int a = n % 10;
            n = n/ 10;

            if(b > Integer.MAX_VALUE/10 || (b == Integer.MAX_VALUE/10)&& a>7) return 0;

            if(b < Integer.MIN_VALUE/10 || (b == Integer.MIN_VALUE/10)&& a<-8) return 0;

            b = b*10 +a;
        }

        return b;
    }
}