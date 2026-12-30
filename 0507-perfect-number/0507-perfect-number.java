class Solution {
    public boolean checkPerfectNumber(int num) {
int sum =0;

        for(int i =1; i <=Math.sqrt(num);i++){

            if(num%i==0){
                
                sum = sum+i;

                  if((num/i)!=i){
                sum = sum+num/i;

                }
                
            }
          

        }

        return sum-num==num;
        
    }
}