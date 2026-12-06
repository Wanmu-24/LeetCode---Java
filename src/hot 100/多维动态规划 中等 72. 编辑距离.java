// 二维数组 改写题解为下标1开始
class Solution {
    public int minDistance(String text1, String text2) {
        char[] s = text1.toCharArray();
        char[] t = text2.toCharArray();
        int n = s.length;
        int m = t.length;
        int[][] f = new int[n + 1][m + 1];

        // 边界：i=0（空串）、j=0（空串）
        for (int j = 1; j <= m; j++) {
            f[0][j] = j;
        }
        for (int i = 1; i <= n; i++) {
            f[i][0] = i;
        }

        // i,j 从 1 开始遍历
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s[i - 1] == t[j - 1]) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    f[i][j] = Math.min(Math.min(f[i - 1][j], f[i][j - 1]), f[i - 1][j - 1]) + 1;
                }
            }
        }
        return f[n][m];
    }
}

// 滚动数组
class Solution {
    public int minDistance(String text1, String text2) {
        char[] s = text1.toCharArray();
        char[] t = text2.toCharArray();
        int n = s.length;
        int m = t.length;
        int[][] f = new int[2][m + 1];
        for (int j = 1; j <= m; j++) {
            f[0][j] = j;
        }
        for (int i = 1; i <= n; i++) {
            f[i % 2][0] = i;
            for (int j = 1; j <= m; j++) {
                if (s[i - 1] == t[j - 1]) {
                    f[i % 2][j] = f[(i - 1) % 2][j - 1]; 
                } else {
                    f[i % 2][j] = Math.min(Math.min(f[(i - 1) % 2][j - 1], f[(i - 1) % 2][j]), f[i % 2][j - 1]) + 1;
                }
            }
        }
        return f[n % 2][m];
    }
}

// 一维数组
class Solution {
    public int minDistance(String text1, String text2) {
        char[] s = text1.toCharArray();
        char[] t = text2.toCharArray();
        int n = s.length;
        int m = t.length;
        int[] f = new int[m + 1];
        for (int j = 1; j <= m; j++) {
            f[j] = j;
        }
        for (int i = 1; i <= n; i++) {
            int pre = f[0];
            f[0]++;
            for (int j = 1; j <= m; j++) {
                int temp = f[j];
                if (s[i - 1] == t[j - 1]) {
                    f[j] = pre;
                } else {
                    f[j] = Math.min(Math.min(f[j - 1], f[j]), pre) + 1;
                }
                pre = temp;
            }
        }
        return f[m];
    }
}

// 题解 下标从0开始
class Solution {
    public int minDistance(String text1, String text2) {
        char[] t = text2.toCharArray();
        int m = t.length;
        int[] f = new int[m + 1];
        for (int j = 0; j < m; j++) {
            f[j + 1] = j + 1;
        }
        for (char x : text1.toCharArray()) {
            int pre = f[0];
            f[0]++; // f[0] = i + 1
            for (int j = 0; j < m; j++) {
                int tmp = f[j + 1];
                f[j + 1] = x == t[j] ? pre : Math.min(Math.min(f[j + 1], f[j]), pre) + 1;
                pre = tmp;
            }
        }
        return f[m];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/edit-distance/solutions/2133222/jiao-ni-yi-bu-bu-si-kao-dong-tai-gui-hua-uo5q/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。