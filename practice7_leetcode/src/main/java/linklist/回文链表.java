package linklist;

public class 回文链表 {
    public boolean isPalindrome(ListNode head) {
        //  方法1：遍历链表，把链表中的值放到list中，然后判断这个list是不是回文的
        //  方法2：直接反转链表，然后遍历两个链表比较,空间复杂度还是O(n)
        //  方法3：还是反转链表，但是先使用快慢指针，找到中间节点，分为前后部分
        //         然后把后半部分进行反转，反转完成后和后半部分进行比较

        // 节点数量为0或者1的情况，直接返回true
        if (head == null || head.next == null) {
            return true;
        }
        ListNode slowPre = null;
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slowPre = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode l1 = head;
        ListNode l2 = null;
        // 处理链表的节点数量分别为奇数和偶数的情况
        if (fast == null) {
            // 节点数量为奇数的情况, 只有一个节点的时候要特殊处理
            slowPre.next = null;
            l2 = reverseLinkedList(slow.next);
        } else {
            // 节点数量为偶数的情况
            l2 = reverseLinkedList(slow.next);
            slow.next = null;
        }
        // 比较l1和l2
        while (l1 != null && l2 != null) {
            if (l1.val != l2.val) {
                return false;
            }
            l1 = l1.next;
            l2 = l2.next;
        }
        return true;
    }

    public ListNode reverseLinkedList(ListNode cur) {
        // 使用头插法进行链表反转
        ListNode head = null;
        while (cur != null) {
            ListNode temp = cur.next;
            cur.next = head;
            head = cur;
            cur = temp;
        }
        return head;
    }
}
