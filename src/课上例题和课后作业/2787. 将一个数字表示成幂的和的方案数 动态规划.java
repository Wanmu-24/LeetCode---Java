class Solution {
    public int numberOfWays(int n, int x) {
        final int MOD = 1_000_000_007;
        // f[i] 表示 幂的和为 i 的方案数字
        int[] f = new int[n + 1];
        f[0] = 1;
        for (int i = 1; Math.pow(i, x) <= n; i++) {
            int p = (int)Math.pow(i, x);
            for (int j = n; j >= p; j--) {
                f[j] = (f[j] + f[j - p]) % MOD;
            }
        }
        return f[n];
    }
}


// 题解
class Solution {
    int numberOfWays(int n, int x) {
        long[] f = new long[n + 1];
        f[0] = 1;
        // 本题数据范围小，Math.pow 的计算结果一定准确
        for (int i = 1; Math.pow(i, x) <= n; i++) {
            int v = (int) Math.pow(i, x);
            for (int s = n; s >= v; s--) {
                f[s] += f[s - v];
            }
        }
        return (int) (f[n] % 1_000_000_007);
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/ways-to-express-an-integer-as-sum-of-powers/solutions/2354970/0-1-bei-bao-mo-ban-ti-by-endlesscheng-ap09/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。