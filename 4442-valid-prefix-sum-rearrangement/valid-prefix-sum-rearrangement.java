class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long prefix = 0;
        for (int i = 0; i < n; i++) {
            prefix = prefix + nums[i];
        }
        if (prefix == k) {
            return new int[] {};
        }
        Arrays.sort(nums);
        long pref = 0;
        for (int i = 0; i < n; i++) {
            pref += nums[i];
            if (pref == k) {
                if (nums[n - 1] != nums[i]) {
                    swap(nums, i, n - 1);
                } else if (nums[0] != nums[n - 1]) {
                    swap(nums, 0, n - 1);
                } else {
                    return new int[] {};
                }
            }
        }
        return nums;
    }

    private void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}