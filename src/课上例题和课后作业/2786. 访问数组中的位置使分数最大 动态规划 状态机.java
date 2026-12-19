// 自己写的思路 然后抄袭了一下 灵神的 & 1 写法 比 % 2 快
class Solution {
    public long maxScore(int[] nums, int x) {
        long ans = 0;
        int n = nums.length;
        // f定义为前 i + 1 长度 以 偶数 / 奇数结尾的最大值
        long f0 = Long.MIN_VALUE / 2;
        long f1 = Long.MIN_VALUE / 2;
        if ((nums[0] & 1) == 0) {
            f0 = nums[0];
        } else {
            f1 = nums[0];
        }
        for (int i = 1; i < n; i++) {
            int num = nums[i];
            if ((num & 1) == 0) {
                f0 = Math.max(f0, f1 - x) + num;
            } else {
                f1 = Math.max(f1, f0 - x) + num;
            }
        }
        return Math.max(f0, f1);
    }
}

// 题解
class Solution {
    public long maxScore(int[] nums, int x) {
        long[] f = new long[2];
        for (int i = nums.length - 1; i >= 0; i--) {
            int v = nums[i];
            int r = v & 1; // 比 % 2 快一点
            f[r] = Math.max(f[r], f[r ^ 1] - x) + v;
        }
        return f[nums[0] & 1];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/visit-array-positions-to-maximize-score/solutions/2810386/jiao-ni-yi-bu-bu-si-kao-dpcong-ji-yi-hua-jhvr/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。

class Solution {
    public long maxScore(int[] nums, int x) {
        int n = nums.length;
        long[][] f = new long[n + 1][2];
        for (int i = n - 1; i >= 0; i--) {
            int v = nums[i];
            int r = v % 2;
            f[i][r ^ 1] = f[i + 1][r ^ 1]; // v%2 != j 的情况
            f[i][r] = Math.max(f[i + 1][r], f[i + 1][r ^ 1] - x) + v;
        }
        return f[0][nums[0] % 2];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/visit-array-positions-to-maximize-score/solutions/2810386/jiao-ni-yi-bu-bu-si-kao-dpcong-ji-yi-hua-jhvr/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。