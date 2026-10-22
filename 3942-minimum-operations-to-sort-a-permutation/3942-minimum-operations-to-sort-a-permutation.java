
class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        // Case 1: nums is a rotation of [0, 1, 2, ..., n-1]
        boolean normal = true;

        for (int i = 0; i < n; i++) {
            if (nums[i] != (nums[0] + i) % n) {
                normal = false;
                break;
            }
        }

        int ans = Integer.MAX_VALUE;

        if (normal) {
            int d = (n - nums[0]) % n;
            ans = Math.min(d, n - d + 2);
        }

        // Case 2: nums is a rotation of [n-1, ..., 2, 1, 0]
        boolean reversed = true;

        for (int i = 0; i < n; i++) {
            if (nums[i] != (nums[0] - i + n) % n) {
                reversed = false;
                break;
            }
        }

        if (reversed) {
            int k = (n - 1 - nums[0] + n) % n;
            ans = Math.min(ans, Math.min(k, n - k) + 1);
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
