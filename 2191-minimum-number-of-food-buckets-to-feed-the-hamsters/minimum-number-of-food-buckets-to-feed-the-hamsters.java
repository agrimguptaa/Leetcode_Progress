class Solution {
    public int minimumBuckets(String hamsters) {
        int cnt = 0;
        char[] arr = hamsters.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'H') {
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                if (i < arr.length - 1 && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    cnt++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    cnt++;
                } else {
                    return -1;
                }
            }
        }
        return cnt;
    }
}