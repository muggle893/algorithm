package review.part4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class _7组合总和 {
    int[] nums;
    int target;
    int sum = 0;
    List<List<Integer>> res = new ArrayList<>();
    LinkedList<Integer> path = new LinkedList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        this.nums = candidates;
        this.target = target;
        dfs(0);
        return res;
    }
    public void dfs(int cur) {
        if (sum == target) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = cur; i < nums.length; i++) {
            // 剪枝
            if (sum + nums[i] > target) {
                break;
            }
            sum += nums[i];
            path.addLast(nums[i]);
            dfs(i);
            sum -= nums[i];
            path.removeLast();
        }
    }
}
