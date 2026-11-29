// 题解
class Solution {
    public int climbStairs(int n, int[] costs) {
        int f0 = 0, f1 = 0, f2 = 0;
        for (int c : costs) {
            int newF = Math.min(Math.min(f0 + 9, f1 + 4), f2 + 1) + c;
            f0 = f1;
            f1 = f2;
            f2 = newF;
        }
        return f2;
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/climbing-stairs-ii/solutions/3793871/jiao-ni-yi-bu-bu-si-kao-dpcong-ji-yi-hua-lkrf/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。


// 自己写的 比较乱
class Solution {
    public int climbStairs(int n, int[] costs) {
        int len = costs.length;
        int[] dp = new int[len + 1];
        dp[1] = dp[0] + costs[1 - 1] + 1;
        if (n == 1) return dp[1];
        dp[2] = Math.min(dp[0] + costs[2 - 1] + 4, dp[0] + dp[1] + costs[2 - 1] + 1);
        if (n == 2) return dp[2];
        dp[3] = Math.min(Math.min(dp[0] +costs[3 - 1] + 9, dp[0] + dp[1] + costs[3 - 1] + 4), dp[0] + dp[2] + costs[3 - 1] + 1);
        for(int i = 4; i <= n; i++) {
            dp[i] = Math.min(Math.min(dp[i - 3] +costs[i - 1] + 9, dp[i - 2] + costs[i - 1] + 4), dp[i - 1] + costs[i - 1] + 1);
        }
        return dp[n];
    }
}