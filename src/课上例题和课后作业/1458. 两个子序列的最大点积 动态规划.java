class Solution {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[][] f = new int[n + 1][m + 1];
        f[1][1] = nums1[0] * nums2[0];
        for (int i = 2; i <= n; i++) {
            f[i][1] = Math.max(f[i - 1][1], nums1[i - 1] * nums2[0]);
        }
        for (int j = 2; j <= m; j++) {
            f[1][j] = Math.max(f[1][j - 1], nums1[0] * nums2[j - 1]);
        }
        for (int i = 2; i <= n; i++) {
            for (int j = 2; j <= m; j++) {
                f[i][j] = Math.max(nums1[i - 1] * nums2[j - 1], f[i - 1][j - 1] + nums1[i - 1] * nums2[j - 1]);
                f[i][j] = Math.max(f[i][j], Math.max(f[i][j - 1], f[i - 1][j]));     
            }
        }
        return f[n][m];
    }
}

// 题解
class Solution {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        int[][] f = new int[n + 1][m + 1];
        for (int[] row : f) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                f[i + 1][j + 1] = Math.max(
                    Math.max(f[i][j], 0) + nums1[i] * nums2[j],
                    Math.max(f[i][j + 1], f[i + 1][j])
                );
            }
        }
        return f[n][m];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/max-dot-product-of-two-subsequences/solutions/3869919/jiao-ni-yi-bu-bu-si-kao-dpcong-ji-yi-hua-0gct/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。

class Solution {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[][] f = new int[m][n];

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int xij = nums1[i] * nums2[j];
                f[i][j] = xij;
                if (i > 0) {
                    f[i][j] = Math.max(f[i][j], f[i - 1][j]);
                }
                if (j > 0) {
                    f[i][j] = Math.max(f[i][j], f[i][j - 1]);
                }
                if (i > 0 && j > 0) {
                    f[i][j] = Math.max(f[i][j], f[i - 1][j - 1] + xij);
                }
            }
        }

        return f[m - 1][n - 1];
    }
}

作者：力扣官方题解
链接：https://leetcode.cn/problems/max-dot-product-of-two-subsequences/solutions/519006/liang-ge-zi-xu-lie-de-zui-da-dian-ji-by-jwqux/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。