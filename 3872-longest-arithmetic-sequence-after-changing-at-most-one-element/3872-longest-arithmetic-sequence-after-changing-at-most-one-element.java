
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int m = n - 1;

        int[] diff = new int[m];

        // Step 1: Build difference array
        for (int i = 0; i < m; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        // Step 2: Calculate consecutive equal differences
        int[] left = new int[m];
        int[] right = new int[m];

        for (int i = 0; i < m; i++) {
            left[i] = 1;

            if (i > 0 && diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = m - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < m - 1 && diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Find maximum length
        int ans = 2;

        for (int i = 0; i < m; i++) {

            // No replacement
            ans = Math.max(ans, left[i] + 1);

            // Replace last element
            if (i + 1 < m) {
                ans = Math.max(ans, left[i] + 2);
            }

            // Replace first element
            if (i > 0) {
                ans = Math.max(ans, right[i] + 2);
            }
        }

        // Step 4: Replace an internal element
        for (int i = 0; i < m - 1; i++) {

            long sum = (long) diff[i] + diff[i + 1];

            if (sum % 2 != 0) {
                continue;
            }

            int d = (int) (sum / 2);

            int l = 0;
            int r = 0;

            if (i > 0 && diff[i - 1] == d) {
                l = left[i - 1];
            }

            if (i + 2 < m && diff[i + 2] == d) {
                r = right[i + 2];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return ans;
    }
}
