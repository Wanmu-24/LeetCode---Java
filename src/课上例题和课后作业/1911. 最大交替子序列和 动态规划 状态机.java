// 题解
class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long[][] f = new long[n + 1][2];
        f[0][0] = 0;
        f[0][1] = Long.MIN_VALUE / 2;
        for (int i = 0; i < n; i++) {
            f[i + 1][0] = Math.max(f[i][0], f[i][1] - nums[i]);
            f[i + 1][1] = Math.max(f[i][1], f[i][0] + nums[i]);
        }
        return f[n][1];
    }
}


// 题解
class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        // 偶数
        long even = 0;
        // 奇数
        long odd = Long.MIN_VALUE / 2;
        for (int i = 0; i < n; i++) {
            long newEven = Math.max(odd - nums[i], even);
            odd = Math.max(odd, even + nums[i]);
            even = newEven;
        }
        return odd;
    }
}