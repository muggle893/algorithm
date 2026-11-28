package review.part4;

import java.util.ArrayList;
import java.util.List;

public class _8字母大小写全排列 {
    List<String> res = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    int n;
    char[] s;
    public List<String> letterCasePermutation(String s) {
        this.n = s.length();
        this.s = s.toCharArray();
        dfs(0);
        return res;
    }

    public void dfs(int cur) {
        if (cur == n) {
            res.add(path.toString());
            return;
        }
        if (s[cur] >= '0' && s[cur] <= '9') {
            path.append(s[cur]);
            dfs(cur + 1);
            path.deleteCharAt(path.length() - 1);
        } else {
            char c = s[cur];
            path.append(c);
            dfs(cur + 1);
            path.deleteCharAt(path.length() - 1);
            if (Character.isLowerCase(c)) {
                c = Character.toUpperCase(c);
            } else {
                c = Character.toLowerCase(c);
            }
            path.append(c);
            dfs(cur + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
