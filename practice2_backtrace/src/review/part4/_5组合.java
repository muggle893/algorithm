package review.part4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class _5组合 {
    List<List<Integer>> res = new ArrayList<>();
    LinkedList<Integer> path = new LinkedList<>();
    int k;
    int n;
    public List<List<Integer>> combine(int n, int k) {
        // 全部的组合可以分为:
        // 包含1的全部组合
        // 包含2但是不包含1的组合
        // 包含3但是不包含2和1的组合
        // 以此类推
        this.k = k;
        this.n = n;
        dfs(1);
        return res;
    }
    public void dfs(int cur) {
        if (path.size() == k) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = cur; i <= n; i++) {
            path.addLast(i);
            dfs(i + 1);
            path.removeLast();
        }
    }
}
