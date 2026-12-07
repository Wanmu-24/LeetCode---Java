// 二维数组
class Solution {
    public int minDistance(String word1, String word2) {
        char[] s = word1.toCharArray();
        char[] t = word2.toCharArray();
        int n = s.length;
        int m = t.length;
        int[][] f = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            f[i][0] = i;
        }
        for (int j = 0; j <= m; j++) {
            f[0][j] = j;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s[i - 1] == t[j - 1]) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    f[i][j] = Math.min(f[i - 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        return f[n][m];
    }
}

// 滚动数组
class Solution {
    public int minDistance(String word1, String word2) {
        char[] s = word1.toCharArray();
        char[] t = word2.toCharArray();
        int n = s.length;
        int m = t.length;
        int[][] f = new int[2][m + 1];
        // for (int i = 0; i < 2; i++) {
        //     f[i][0] = i;
        // }
        for (int j = 0; j <= m; j++) {
            f[0][j] = j;
        }
        for (int i = 1; i <= n; i++) {
            // 在这里初始化 f[i][0];
            f[i % 2][0] = i;
            for (int j = 1; j <= m; j++) {
                if (s[i - 1] == t[j - 1]) {
                    f[i % 2][j] = f[(i - 1) % 2][j - 1];
                } else {
                    f[i % 2][j] = Math.min(f[(i - 1) % 2][j], f[i % 2][j - 1]) + 1;
                }
            }
        }
        return f[n % 2][m];
    }


// 一维数组
class Solution {
    public int minDistance(String word1, String word2) {
        char[] s = word1.toCharArray();
        char[] t = word2.toCharArray();
        int n = s.length;
        int m = t.length;
        int[] f = new int[m + 1];
        for (int i = 0; i <= m; i++) {
            f[i] = i;
        }
        for (int i = 1; i <= n; i++) {
            int pre = f[0];
            f[0]++;
            for (int j = 1; j <= m; j++) {
                int temp = f[j];
                if (s[i - 1] == t[j - 1]) {
                    f[j] = pre;
                } else {
                    f[j] = Math.min(f[j], f[j - 1]) + 1;
                }
                pre = temp;
            }
        }
        return f[m];
    }
}