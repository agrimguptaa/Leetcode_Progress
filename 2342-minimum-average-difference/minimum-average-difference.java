class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int ans = 0;
        long min = Long.MAX_VALUE, csum = 0;
        for (int i = 0; i < n; i++) {
            csum += nums[i];
            long leftAvg = csum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (sum - csum) / (n - 1 - i);
            long curr = Math.abs(leftAvg - rightAvg);
            if (curr < min) {
                min = curr;
                ans = i;
            }
        }
        return ans;
    }
}