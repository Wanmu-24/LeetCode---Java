// 题解 叫AI优化写的
class Solution {
    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {
        int n = obstacles.length;
        int[] ans = new int[n];
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = obstacles[i];
            int m = upperBound(list, x);
            if (m == list.size()) {
                list.add(x);
            } else {
                list.set(m, x);
            }
            ans[i] = m + 1;
        }
        return ans;
    }

    private int upperBound(List<Integer> list, int target) {
        int left = -1;
        int right = list.size();
        while (left + 1 < right) {
            int mid = (left + right) / 2;
            if (list.get(mid) <= target) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return right;
    }
}


// 自己第一次写的 超时没过
class Solution {
    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {
        int n = obstacles.length;
        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        for (int i = 1; i < n; i++) {
            int mx = 0;
            int x = obstacles[i];
            for (int j = 0; j < i; j++) {
                if (x >= obstacles[j]) {
                    mx = Math.max(mx, ans[j]);
                }
            }
            ans[i] = mx + 1;
        }
        return ans;
    }
}