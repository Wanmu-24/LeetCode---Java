// 方法一：排序 + 动态规划 暴力双循环 
class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = scores.length, ans = 0;
        var ids = new Integer[n];
        for (int i = 0; i < n; ++i)
            ids[i] = i;
        Arrays.sort(ids, (i, j) -> scores[i] != scores[j] ? scores[i] - scores[j] : ages[i] - ages[j]);

        var f = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j)
                if (ages[ids[j]] <= ages[ids[i]])
                    f[i] = Math.max(f[i], f[j]);
            f[i] += scores[ids[i]];
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/best-team-with-no-conflicts/solutions/2183029/zui-chang-di-zeng-zi-xu-lie-cong-on2-dao-ojqu/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。

// 方法二：基于值域计算
class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = scores.length, u = 0, ans = 0;
        var ids = new Integer[n];
        for (int i = 0; i < n; ++i) {
            ids[i] = i;
            u = Math.max(u, ages[i]);
        }
        Arrays.sort(ids, (i, j) -> scores[i] != scores[j] ? scores[i] - scores[j] : ages[i] - ages[j]);

        var maxSum = new int[u + 1];
        for (int i : ids) {
            int age = ages[i];
            for (int j = 1; j <= age; ++j)
                maxSum[age] = Math.max(maxSum[age], maxSum[j]);
            maxSum[age] += scores[i];
            ans = Math.max(ans, maxSum[age]);
        }
        return ans;
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/best-team-with-no-conflicts/solutions/2183029/zui-chang-di-zeng-zi-xu-lie-cong-on2-dao-ojqu/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。


// 方法三：树状数组优化 有点看不懂
class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = scores.length;
        var ids = new Integer[n];
        for (int i = 0; i < n; ++i)
            ids[i] = i;
        Arrays.sort(ids, (i, j) -> scores[i] != scores[j] ? scores[i] - scores[j] : ages[i] - ages[j]);

        for (int i : ids)
            update(ages[i], query(ages[i]) + scores[i]);
        return query(MX);
    }

    private static final int MX = 1000;
    private final int[] t = new int[MX + 1];

    // 返回 max(maxSum[:i+1])
    private int query(int i) {
        int mx = 0;
        for (; i > 0; i &= i - 1)
            mx = Math.max(mx, t[i]);
        return mx;
    }

    // 更新 maxSum[i] 为 mx
    private void update(int i, int mx) {
        for (; i <= MX; i += i & -i)
            t[i] = Math.max(t[i], mx);
    }
}

作者：灵茶山艾府
链接：https://leetcode.cn/problems/best-team-with-no-conflicts/solutions/2183029/zui-chang-di-zeng-zi-xu-lie-cong-on2-dao-ojqu/
来源：力扣（LeetCode）
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。


// 自己第一次写的 后面加AI优化一下 不过不算通用思路 算取巧 还是看题解吧
class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = ages.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = scores[i];
            pairs[i][1] = ages[i];
        }
        // 2. 按 arr1 的元素升序排（pairs[i][0] 就是原来的 arr1[i]）
        Arrays.sort(pairs, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        TreeMap<Integer, Integer> map = new TreeMap<>();

        int ans = 0;
        for (int i = 0; i < n; i++) {
            int s = pairs[i][0];
            int a = pairs[i][1];
            Integer key = map.floorKey(a);
            if (key == null) {
                map.put(a, s);
            } else {
                map.put(a, s + map.get(key));
            }
            ans = Math.max(ans, map.get(a));
            Integer higher = map.higherKey(a);
            while (higher != null && map.get(higher) <= map.get(a)) {
                map.remove(higher);
                higher = map.higherKey(a); // 删完之后，重新找下一个
            }
        }
        return ans;

    }

}