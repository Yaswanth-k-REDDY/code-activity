class Solution {
    public int distinctSubseqII(String s) {
        long[] last = new long[26];
        long total = 0;
        long MOD = 1000000007;
        for (char c : s.toCharArray()) {
            int i = c - 'a';
            long newSubseq = (total + 1) % MOD;
            total = (total + newSubseq - last[i] + MOD) % MOD;
            last[i] = newSubseq;
        }
        return (int) total;
    }
}
    
