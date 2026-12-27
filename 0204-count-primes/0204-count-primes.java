class Solution {
    public int countPrimes(int n) {
       boolean[] isPrime = new boolean[n];

        // Initially mark all numbers as prime
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }

        // Mark multiples as non-prime
        for (int i = 2; i * i < n; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Count prime numbers
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        return count;
    }
}