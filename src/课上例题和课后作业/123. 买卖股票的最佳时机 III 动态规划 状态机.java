class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] f = new int[4][2];
        for (int[] row : f) {
            Arrays.fill(row, Integer.MIN_VALUE / 2); // 防止溢出
        }
        for (int j = 1; j < 4; j++) {
            f[j][0] = 0;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 3; j > 0; j--) {
                f[j][0] = Math.max(f[j][0], f[j][1] + prices[i]);
                f[j][1] = Math.max(f[j][1], f[j - 1][0] - prices[i]);
            }
        }
        return f[4 - 1][0];
    }
}


// 题解
// 本题相当于 188. 买卖股票的最佳时机 IV 的 k=2 的情况，做法是完全一样的，请看 我的题解。
class Solution {
    public int maxProfit(int[] prices) {
        final int k = 2;
        int[][] f = new int[k + 2][2];
        for (int j = 1; j <= k + 1; j++) {
            f[j][1] = Integer.MIN_VALUE / 2; // 防止溢出
        }
        f[0][0] = Integer.MIN_VALUE / 2;
        for (int p : prices) {
            for (int j = k + 1; j > 0; j--) {
                f[j][0] = Math.max(f[j][0], f[j][1] + p);
                f[j][1] = Math.max(f[j][1], f[j - 1][0] - p);
            }
        }
        return f[k + 1][0];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/solutions/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。