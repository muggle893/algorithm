package review.part4;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class _4括号生成 {
    public static void main(String[] args) {
        _4括号生成 obj = new _4括号生成();
        List<String> ret = obj.generateParenthesis(3);
        ret.stream().forEach(System.out::println);
    }

    int n;
    StringBuilder path = new StringBuilder();
    List<String> res = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        // n表示生成括号的对数
        // n = 3的时候，生成的有效括号组合的字符串的长度为：6
        // 枚举每一个位置的括号类型：左括号(， 右括号)
        // n最大为8, 那么长度最大为16，枚举算法的时间复杂度为2^16 = 65536
        // 时间复杂度很低，所以这道题可以用暴力枚举来做
        // 判断一个字符串是否是合法的括号组合的时间复杂度为o(n)
        // 总的时间复杂度为：O(n * 2^n)
        // 对于这道题来说不会超时
        this.n = n * 2;
        dfs(0);
        return res;
    }

    public void dfs(int cur) {
        if (cur == n) {
            String pathStr = path.toString();
            if (isValid(pathStr)) {
                res.add(path.toString());
            }
            return;
        }
        // 插入(
        path.append('(');
        dfs(cur + 1);
        path.deleteCharAt(path.length() - 1);

        // 插入)
        path.append(')');
        dfs(cur + 1);
        path.deleteCharAt(path.length() - 1);
    }

    public boolean isValid(String s) {
        // 遇到左括号就放入栈中
        // 遇到右括号就把栈中的一个左括号出栈，如果栈为空就返回false
        Deque<Character> stack = new LinkedList<>();
        char[] cs = s.toCharArray();
        for (int i = 0; i < cs.length; i++) {
            if (cs[i] == '(') {
                stack.push(cs[i]);
            } else {
                if (stack.isEmpty()) {
                    return false;
                } else {
                    stack.pop();
                }
            }
        }
        if (!stack.isEmpty()) {
            return false;
        }
        return true;
    }
}
