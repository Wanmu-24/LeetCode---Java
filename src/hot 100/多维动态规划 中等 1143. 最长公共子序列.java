// 二维数组
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n1 = text1.length();
        int n2 = text2.length();
        // f[i][j] 表示text1的前i位 和 text2 的前j位 的最长公共子序列长度
        // 所以要是 i 和 j 有一个是0 数组值也必须为0
        int[][] f = new int[n1 + 1][n2 + 1];
        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    f[i][j] = Math.max(f[i - 1][j - 1] + 1, f[i][j]);
                }
            }
        }
        return f[n1][n2];
    }
}


// 滚动数组
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n1 = text1.length();
        int n2 = text2.length();
        
        // 第一维长度固定为 2
        int[][] f = new int[2][n2 + 1];

        for (int i = 1; i <= n1; i++) {
            int cur = i % 2;       // 当前行
            int prev = (i - 1) % 2; // 上一行

            for (int j = 1; j <= n2; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    // 相等：左上角 + 1
                    f[cur][j] = f[prev][j - 1] + 1;
                } else {
                    // 不相等：正上方 和 正左方 取最大
                    f[cur][j] = Math.max(f[prev][j], f[cur][j - 1]);
                }
            }
        }
        
        // 最后的结果在最后一行，因为 n1 可能很大，所以取模
        return f[n1 % 2][n2];
    }
}

// 一维数组
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        // 保证列数 n2 较小，节省空间
        // if (n < m) return longestCommonSubsequence(text2, text1);
        char[] t = text2.toCharArray();

        int[] f = new int[m + 1];

        for(char x : text1.toCharArray() ){
            int pre = 0; // ⭐️ 关键：用来暂存左上角 f[i-1][j-1] 的值
            
            for (int j = 1; j <= m; j++) {
                int temp = f[j]; // 暂存原本的 f[i-1][j]（正上方），因为下面要被覆盖
                
                if (x == t[j - 1]) {
                    f[j] = pre + 1; // 左上角 + 1
                } else {
                    f[j] = Math.max(f[j], f[j - 1]); // 正上方 和 正左方 取最大
                }
                
                pre = temp; // 把刚才暂存的正上方，变成下一轮的左上角
            }
        }
        return f[m];
    }
}

// 题解 截取最后的一维数组题解部分
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        char[] t = text2.toCharArray();
        int m = t.length;
        int[] f = new int[m + 1];
        for (char x : text1.toCharArray()) {
            int pre = 0; // f[0]
            for (int j = 0; j < m; j++) {
                int tmp = f[j + 1];
                f[j + 1] = x == t[j] ? pre + 1 : Math.max(f[j + 1], f[j]);
                pre = tmp;
            }
        }
        return f[m];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/longest-common-subsequence/solutions/2133188/jiao-ni-yi-bu-bu-si-kao-dong-tai-gui-hua-lbz5/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。