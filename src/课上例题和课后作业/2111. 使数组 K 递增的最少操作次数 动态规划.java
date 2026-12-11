class Solution {
    public int kIncreasing(int[] arr, int k) {
        int n = arr.length;
        int ans = 0;
        List<Integer> g = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            g.clear();
            int cnt = 0;
            for (int j = i; j < n; j += k) {
                cnt++;
                int x = arr[j];
                int pos = upperBound(g, x);
                if (pos == g.size()) {
                    g.add(x);
                } else {
                    g.set(pos, x);
                }
            }
            ans += cnt - g.size();
        }
        return ans;
    }

    // 非严格递增 所以我需要返回第一个大于target的位置
    private int upperBound(List<Integer>g, int target) {
        int left = -1;
        int right = g.size();
        // g.get(right) > target;
        // g.get(left) <= target;
        while (left + 1 < right) {
            int mid = (left + right) / 2;
            if (g.get(mid) > target) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }
}