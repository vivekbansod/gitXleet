class Solution {
    public int reverse(int x) {
        int rev = 0;


        while (x !=0) {
            int lastd = x % 10;
            if (rev > Integer.MAX_VALUE / 10 ||
    (rev == Integer.MAX_VALUE / 10 && lastd > 7) ||
    rev < Integer.MIN_VALUE / 10 ||
    (rev == Integer.MIN_VALUE / 10 && lastd < -8)) {

    return 0;
}

            x = x / 10;
            
                            rev =rev*10+lastd;

        

    }
            return rev;
}
}