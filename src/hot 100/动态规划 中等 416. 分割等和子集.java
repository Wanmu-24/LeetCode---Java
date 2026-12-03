class Solution {
    public boolean canPartition(int[] nums) {
        int s = 0;
        for (int x : nums) {
            s += x;
        }
        if (s % 2 == 1) return false;
        int n = s / 2;
        // 如果和为 n 的有 就算true 否则false
        // f[i] 为有没有和为 i 的子集
        boolean[] f = new boolean[n + 1];
        f[0] = true;
        for (int x : nums) {
            for (int j = n; j >= x; j--) {
                if (!f[j]) {
                    f[j] = f[j - x];
                }
            }
        }
        return f[n];
    }
}


// 题解
class Solution {
    public boolean canPartition(int[] nums) {
        int s = 0;
        for (int x : nums) {
            s += x;
        }
        if (s % 2 != 0) {
            return false;
        }
        s /= 2; // 注意这里把 s 减半了

        boolean[] f = new boolean[s + 1];
        f[0] = true;
        int s2 = 0;
        for (int x : nums) {
            s2 = Math.min(s2 + x, s);
            for (int j = s2; j >= x; j--) {
                f[j] = f[j] || f[j - x];
            }
            if (f[s]) {
                return true;
            }
        }
        return false;
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/partition-equal-subset-sum/solutions/2785266/0-1-bei-bao-cong-ji-yi-hua-sou-suo-dao-d-ev76/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。