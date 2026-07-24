class Solution {
    public int countPrimeSetBits(int left, int right) {
        Set<Integer> prime = Set.of(2, 3, 5, 7, 11, 13, 17, 19);
        int ans = 0;

        for (int i = left; i <= right; i++) {
            int bits = Integer.bitCount(i);
            if (prime.contains(bits))
                ans++;
        }

        return ans;
    }
}