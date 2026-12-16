// 
class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] f = new int[n + 1][2];
        f[0][0] = 0;
        f[0][1] = Integer.MIN_VALUE / 2;
        for (int i = 0; i < n; i++) {
            int p = prices[i];
            f[i + 1][0] = Math.max(f[i][0], f[i][1] - fee + p);
            f[i + 1][1] = Math.max(f[i][1], f[i][0] - p);
        }
        return f[n][0];
    }
}


// 题解
class Solution {
    public int maxProfit(int[] prices, int fee) {
        int f0 = 0;
        int f1 = Integer.MIN_VALUE / 2;
        for (int p : prices) {
            int newF0 = Math.max(f0, f1 + p - fee);
            f1 = Math.max(f1, f0 - p);
            f0 = newF0;
        }
        return f0;
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/solutions/2469505/shi-pin-gu-piao-mai-mai-tong-yong-fang-f-0u38/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。