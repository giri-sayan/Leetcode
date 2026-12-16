class Solution {
    public static int gcd(int a, int b) {
            return helper(Math.min(a,b),Math.max(a,b));
    }
        
        public static int helper(int a, int b){
            if(a==0)return b;
            return helper(b%a,a);
        }
        
        
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna