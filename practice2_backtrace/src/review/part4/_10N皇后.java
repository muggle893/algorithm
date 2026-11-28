package review.part4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _10N皇后 {

    char[][] board;
    boolean[] colVisited;
    boolean[] diagSum;
    boolean[] diagDiff;
    int n;
    List<List<String>> res = new ArrayList<List<String>>();
    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        board = new char[n][n];
        colVisited = new boolean[n];
        diagSum = new boolean[2 * n - 1];
        diagDiff = new boolean[2 * n - 1];

        // 初始化
        for (int i = 0; i < n; i++){
            Arrays.fill(board[i], '.');
        }
        dfs(0);
        return res;
    }
    public void dfs(int row) {
        if (row == n) {
            List<String> tmp = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                tmp.add(String.valueOf(board[i]));
            }
            res.add(tmp);
            return;
        }
        for (int col = 0; col < n; col++) {
            int sum = row + col;
            int diff = row - col + n - 1;
            if (colVisited[col] || diagSum[sum] || diagDiff[diff]) {
                // 继续拜访下一个皇后
                continue;
            }
            // 在dfs前检查矩阵是否合法，进行剪枝操作
            board[row][col] = 'Q';
            colVisited[col] = diagSum[sum] = diagDiff[diff] = true;
            dfs(row + 1);
            colVisited[col] = diagSum[sum] = diagDiff[diff] = false;
            board[row][col] = '.';
        }
    }
}
