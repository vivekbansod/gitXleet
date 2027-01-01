// class Solution {
//     public int countPrimes(int n) {

// int count=0;


//         for(int i=2; i<n;i++){
//             int factors=0;


//             for(int j =1;j*j<=i;j++){

//                 if(i%j==0){
//                     factors++;
//                     if((i/j)!=j){
//                         factors++;
//                     }
//                 }
//             }
//             if(factors==2){
//             count++;
//         }
//         }
        
//             return count;



//     }
// }

// class Solution {
    

// public boolean isprime(int n){

//     int count =0;

// for(int i = 1; i*i<=n;i++){

//     if(n%i==0){
//         count++;
//         if((n/i)!=i){

//             count++;

//         }
//     }


// }
// return count== 2;
// }


// public boolean isprime(int n){
// for(int int )



// }


// public int countPrimes(int num) {
// int ucount=0;

// for(int i =2 ;i<num ; i++){

// if(isprime(i)){

//     ucount++;

// }

// }
// return ucount;
// }


//     }

// class Solution {

//     public boolean isPrime(int n) {
//         if (n < 2) return false;

//         for (int i = 2; i <= n / i; i++) {
//             if (n % i == 0) {
//                 return false;
//             }
//         }

//         return true;
//     }

//     public int countPrimes(int n) {
//         int count = 0;

//         for (int i = 2; i < n; i++) {
//             if (isPrime(i)) {
//                 count++;
//             }
//         }

//         return count;
//     }
// }



class Solution {
    public int countPrimes(int n) {

        boolean[] prime = new boolean[n];

        for (int i = 2; i < n; i++) {
            prime[i] = true;
        }

        for (int i = 2; i <= n / i; i++) {

            if (prime[i]) {

                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        int count = 0;

        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                count++;
            }
        }

        return count;
    }
}