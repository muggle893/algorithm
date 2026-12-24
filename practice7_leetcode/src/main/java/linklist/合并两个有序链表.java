package linklist;

public class 合并两个有序链表 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        ListNode head = null;
        ListNode tail = null;
        while (list1 != null && list2 != null) {
            ListNode appendNode = null;
            if (list1.val < list2.val) {
                appendNode = list1;
                list1 = list1.next;
            } else {
                appendNode = list2;
                list2 = list2.next;
            }
            if (tail == null) {
                head = appendNode;
                tail = appendNode;
            } else {
                tail.next = appendNode;
                tail = appendNode;
            }
            tail.next = null;
        }
        while (list1 != null) {
            tail.next = list1;
            tail = list1;
            list1 = list1.next;
            tail.next = null;
        }
        while (list2 != null) {
            tail.next = list2;
            tail = list2;
            list2 = list2.next;
            tail.next = null;
        }
        return head;
    }
}
