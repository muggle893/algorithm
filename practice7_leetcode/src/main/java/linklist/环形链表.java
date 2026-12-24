package linklist;

public class 环形链表 {
    public boolean hasCycle(ListNode head) {
        // 算法思想：
        // 1 利用快慢指针，如果链表有环的话快指针会追上慢指针
        // 2 因为存在没有换的情况所以中间要判断是否没有环，利用块指针来判断就行
        if (head == null || head.next == null ) {
            return false;
        }
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            if (fast == slow) {
                return true;
            } else {
                slow = slow.next;
                fast = fast.next.next;
            }
        }
        return false;
    }
}
