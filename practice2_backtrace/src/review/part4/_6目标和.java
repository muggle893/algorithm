package review.part4;

public class _6目标和 {
    int n;
    int res = 0;
    int sum = 0;
    int target;
    int[] nums;
    public int findTargetSumWays(int[] nums, int target) {
        n = nums.length;
        this.target = target;
        this.nums = nums;
        dfs(0);
        return res;
    }

    public void dfs(int i) {
        if (i == n) {
            if (sum == target) {
                res++;
            }
            return;
        }
        sum += nums[i];
        dfs(i + 1);
        sum -= nums[i];

        sum += (-nums[i]);
        dfs(i + 1);
        sum -= (-nums[i]);
    }
}
