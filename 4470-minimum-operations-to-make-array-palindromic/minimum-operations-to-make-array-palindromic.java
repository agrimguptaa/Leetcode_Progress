class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> parent = new HashMap<>();
        int ans = 0;
        int left = 0, right = nums.length - 1;
        while (left < right) {
            if (union(nums[left], nums[right], parent)) {
                ans++;
            }
            left++;
            right--;
        }
        return ans;
    }

    private boolean union(int x, int y, Map<Integer, Integer> parent) {
        int rootX = find(x, parent);
        int rootY = find(y, parent);
        if (rootX == rootY) {
            return false;
        }
        parent.put(rootX, rootY);
        return true;
    }

    private int find(int x, Map<Integer, Integer> parent) {
        parent.putIfAbsent(x, x);
        if (parent.get(x) != x) {
            parent.put(x, find(parent.get(x), parent));
        }
        return parent.get(x);
    }
}