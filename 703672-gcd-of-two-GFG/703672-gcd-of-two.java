class Solution {
    public static int gcd(int a, int b) {
        // code here
        int hcf=1;
        for(int i=2;i<=Math.min(a,b);i++){
            if(a%i==0&&b%i==0)
            hcf=i;
        }
        return hcf;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna