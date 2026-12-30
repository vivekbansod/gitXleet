class Solution {
    public boolean isPalindrome(int x) {
        

        int rev= 0;
        int newx = x;


        while(x>0){

            int lastd = x%10;
            x=x/10;

            rev = rev*10+lastd;


        }
           if(newx==rev){
            return true;
        }else{
            return false;
        }
     
    }
}