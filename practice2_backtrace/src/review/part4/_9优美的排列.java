package review.part4;

public class _9优美的排列 {
    int res = 0;
    int n;
    boolean[] visited;
    public int countArrangement(int n) {
        this.n = n;
        this.visited = new boolean[n + 1];
        dfs(1);
        return res;
    }

    public void dfs(int i) {
        if (i > n) {
            res++;
            return;
        }
        for (int num = 1; num <= n; num++) {
            if (!visited[num] && valid(i, num)) {
                visited[num] = true;
                dfs(i + 1);
                visited[num] = false;
            }
        }
    }

    public boolean valid(int v1, int v2) {
        if (v1 % v2 == 0 || v2 % v1 == 0) {
            return true;
        }
        return false;
    }
}
