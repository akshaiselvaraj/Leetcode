class Solution {
    public int countHomogenous(String s) {
        int mod = 1000000007;
        int n = s.length();
        int count = 0;
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            }else {
                count = 1;
            }
            ans += count;
            ans %= mod;
        }
        return (int) ans;
    }
}