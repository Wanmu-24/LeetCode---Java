// 题解
// 前言
// 正难则反，计算最多保留多少个数。这些保留的数必须是非递减的。


// 方法一：最长非递减子序列
class Solution {
    public int minimumOperations(List<Integer> nums) {
        List<Integer> g = new ArrayList<>();
        for (int x : nums) {
            int j = upperBound(g, x);
            if (j == g.size()) {
                g.add(x);
            } else {
                g.set(j, x);
            }
        }
        return nums.size() - g.size();
    }

    // 开区间写法
    private int upperBound(List<Integer> g, int target) {
        int left = -1, right = g.size(); // 开区间 (left, right)
        while (left + 1 < right) { // 区间不为空
            // 循环不变量：
            // nums[left] <= target
            // nums[right] > target
            int mid = (left + right) >>> 1;
            if (g.get(mid) > target) {
                right = mid; // 范围缩小到 (left, mid)
            } else {
                left = mid; // 范围缩小到 (mid, right)
            }
        }
        return right;
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/sorting-three-groups/solutions/2396466/liang-chong-fei-bao-li-zuo-fa-liszhuang-38zac/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。


// 方法二：多维 DP
class Solution {
    public int minimumOperations(List<Integer> nums) {
        int n = nums.size();
        int[][] f = new int[n + 1][4];
        for (int i = 0; i < n; i++) {
            int x = nums.get(i);
            for (int j = 1; j <= 3; j++) {
                if (j < x) {
                    f[i + 1][j] = f[i][j];
                } else {
                    f[i + 1][j] = Math.max(f[i][j], f[i][x] + 1);
                }
            }
        }
        return n - f[n][3];
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/sorting-three-groups/solutions/2396466/liang-chong-fei-bao-li-zuo-fa-liszhuang-38zac/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。


// 方法三：合法子序列 DP
// 一般定义 f[x] 表示以元素 x 结尾的合法子序列的最长长度/个数/元素和，从子序列的倒数第二个数转移过来。
class Solution {
    public int minimumOperations(List<Integer> nums) {
        int[] f = new int[4];
        for (int x : nums) {
            int mx = 0;
            for (int j = 1; j <= x; j++) {
                mx = Math.max(mx, f[j]);
            }
            f[x] = mx + 1;
        }
        return nums.size() - Arrays.stream(f).max().getAsInt();
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/sorting-three-groups/solutions/2396466/liang-chong-fei-bao-li-zuo-fa-liszhuang-38zac/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。

// 自己根据上面的方法三 加了点注释 方便理解
class Solution {
    public int minimumOperations(List<Integer> nums) {
        // f[x] 的定义是：严格以数字 x 结尾的最长非递减子序列的长度
        int[] f = new int[4];
        for (int x : nums) {
            int mx = 0;
            for (int j = 1; j <= x; j++) {
                mx = Math.max(mx, f[j]); // 第一步：只找前驱的最大值 找到最大的前驱 因为要求非递减 所以范围是 1 - x
            }
            f[x] = mx + 1; // 把自己接到前驱后
        }
        return nums.size() - Math.max(f[1], Math.max(f[2], f[3]));
    }
}




// 自己写的
class Solution {
    public int minimumOperations(List<Integer> nums) {
        int n = nums.size();
        if (n == 1) return 0;
        // f[i] 定义为 以 nums的第i + 1个结尾的数组 的最小操作数
        int[] f = new int[n];
        Arrays.fill(f, n - 1);
        int ans = Integer.MAX_VALUE;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums.get(i) >= nums.get(j)) {
                    f[i] = Math.min(f[i], f[j] - 1);
                }
            }
            ans = Math.min(ans, f[i]);
        }
        return ans;
    }
}