// 根据自己第一次写的思路 叫AI优化过后的代码
class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        char[] s1 = str1.toCharArray();
        char[] s2 = str2.toCharArray();
        int n = s1.length;
        int m = s2.length;
        
        // 1. 正常计算 LCS 长度 DP 表
        int[][] f = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1[i - 1] == s2[j - 1]) {
                    f[i][j] = f[i - 1][j - 1] + 1;
                } else {
                    f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                }
            }
        }

        // 2. 从后往前回溯，一边找 LCS，一边拼装答案
        StringBuilder sb = new StringBuilder();
        int i = n, j = m;
        while (i > 0 || j > 0) {
            if (i == 0) {
                // s1 空了，把 s2 剩下的一股脑全加上
                sb.append(s2[--j]);
            } else if (j == 0) {
                // s2 空了，把 s1 剩下的一股脑全加上
                sb.append(s1[--i]);
            } else if (s1[i - 1] == s2[j - 1]) {
                // 字符匹配，属于公共部分，加一次即可
                sb.append(s1[i - 1]);
                i--;
                j--;
            } else if (f[i - 1][j] >= f[i][j - 1]) {
                // 匹配不上，且上方的 LCS 值更大，说明 s1[i-1] 不在 LCS 里
                // 但它必须出现在最终答案中，所以加上它，i 往回退
                sb.append(s1[i - 1]);
                i--;
            } else {
                // 同理，左边的 LCS 值更大，把 s2[j-1] 加上，j 往回退
                sb.append(s2[j - 1]);
                j--;
            }
        }
        
        // 因为是从后往前遍历的，最后需要反转
        return sb.reverse().toString();
    }
}


// 自己写的
class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        if (str1.equals(str2)) {
            return str1;
        }
        char[] s1 = str1.toCharArray();
        char[] s2 = str2.toCharArray();
        int n = s1.length;
        int m = s2.length;
        int[][] f = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1[i - 1] == s2[j - 1]) {
                    f[i][j] = f[i - 1][j - 1] + 1;
                } else {
                    f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                }
            }
        }

        int i = n, j = m;
        StringBuilder sb = new StringBuilder();
        while (i > 0 && j > 0) {
            // 如果当前字符相等，必然来自左上角
            if (s1[i - 1] == s2[j - 1]) {
                sb.append(s1[i - 1]);
                i--;
                j--;
            }
            // 如果上方值更大，往上走
            else if (f[i - 1][j] >= f[i][j - 1]) {
                i--;
            }
            // 如果左边值更大，往左走
            else {
                j--;
            }
        }
        String str3 = sb.reverse().toString();
        char[] s3 = str3.toCharArray();
        int l = s3.length;
        StringBuilder ans = new StringBuilder();
        int k;
        for (i = 0, j = 0, k = 0; i < n || j < m;) {
            if (i < n && j < m) {
                if (s1[i] != s2[j]) {
                    if (k >= l) {
                        ans.append(s1[i]);
                        i++;
                    } else if (s1[i] != s3[k]) {
                        ans.append(s1[i]);
                        i++;
                    } else {
                        ans.append(s2[j]);
                        j++;
                    }
                } else if (k < l && s1[i] == s3[k]) {
                    ans.append(s1[i]);
                    i++;
                    j++;
                    k++;
                }
            } else if (i < n) {
                ans.append(s1[i]);
                i++;
            } else {
                ans.append(s2[j]);
                j++;
            }
        }
        return ans.toString();
    }
}

// 题解 不同的思路 直接求 最短公共超序列
class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        // f[i+1][j+1] 表示 s 的前缀 [0,i] 和 t 的前缀 [0,j] 的最短公共超序列的长度
        char[] s = str1.toCharArray(), t = str2.toCharArray();
        int n = s.length, m = t.length;
        var f = new int[n + 1][m + 1];
        for (int j = 1; j <= m; ++j) f[0][j] = j; // 递归边界
        for (int i = 1; i <= n; ++i) f[i][0] = i; // 递归边界
        for (int i = 0; i < n; ++i)
            for (int j = 0; j < m; ++j)
                if (s[i] == t[j]) // 最短公共超序列一定包含 s[i]
                    f[i + 1][j + 1] = f[i][j] + 1;
                else // 取更短的组成答案
                    f[i + 1][j + 1] = Math.min(f[i][j + 1], f[i + 1][j]) + 1;

        int na = f[n][m];
        var ans = new char[na];
        for (int i = n - 1, j = m - 1, k = na - 1; ; ) {
            if (i < 0) { // s 是空串，剩余的 t 就是最短公共超序列
                System.arraycopy(t, 0, ans, 0, j + 1);
                break; // 相当于递归边界
            }
            if (j < 0) { // t 是空串，剩余的 s 就是最短公共超序列
                System.arraycopy(s, 0, ans, 0, i + 1);
                break; // 相当于递归边界
            }
            if (s[i] == t[j]) { // 公共超序列一定包含 s[i]
                ans[k--] = s[i--]; // 倒着填 ans
                --j; // 相当于继续递归 makeAns(i - 1, j - 1)
            } else if (f[i + 1][j + 1] == f[i][j + 1] + 1)
                ans[k--] = s[i--]; // 相当于继续递归 makeAns(i - 1, j)
            else
                ans[k--] = t[j--]; // 相当于继续递归 makeAns(i, j - 1)
        }
        return new String(ans);
    }
}
