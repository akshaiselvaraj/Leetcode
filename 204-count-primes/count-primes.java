class Solution {
    public int countPrimes(int n) {

        if(n <= 2){
            return 0;
        }

        boolean[] prime = new boolean[n];

        // Initially mark all numbers as prime
        Arrays.fill(prime, true);

        // 0 and 1 are not prime
        prime[0] = false;
        prime[1] = false;

        // Sieve of Eratosthenes
        for(int i = 2; i * i < n; i++){

            if(prime[i]){

                for(int j = i * i; j < n; j += i){
                    prime[j] = false;
                }
            }
        }

        int count = 0;

        for(int i = 2; i < n; i++){

            if(prime[i]){
                count++;
            }
        }

        return count;
    }
}