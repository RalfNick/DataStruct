package com.ralf.linkedlist;

public class LinkedListTemp {

    private static class ListNd {
        public int val;
        public ListNd next;

        public ListNd(int val) {
            this.val = val;
        }
    }

    public boolean hasCycle(ListNd head) {
        if (head == null || head.next == null) {
            return false;
        }
        ListNd slow = head;
        ListNd fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public int kthToLast(ListNd head, int k) {
        if (head == null || k < 1) {
            return -1;
        }
        ListNd slow = head;
        ListNd fast = head;
        while (fast != null) {
            if (k < 0) {
                slow = slow.next;
            }
            k--;
            fast = fast.next;
        }
        return slow.val;
    }

    public ListNd removeElements(ListNd head, int val) {
        if (head == null) {
            return null;
        }
        ListNd dummy = new ListNd(-1);
        dummy.next = head;
        ListNd pre = dummy;
        while (pre.next != null) {
            if (pre.next.val == val) {
                pre.next = pre.next.next;
            } else {
                pre = pre.next;
            }
        }
        return dummy.next;
    }

    public ListNd reverseList(ListNd head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNd pre = null;
        ListNd cur = head;
        while (cur != null) {
            ListNd next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        return pre;
    }

    public ListNd reverseList2(ListNd head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNd newHead = reverseList2(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    private static ListNd palindromNode = null;
    public boolean isPalindrome1(ListNd head) {
        if (head == null || head.next == null) {
            return true;
        }
        palindromNode = head;
        return checkPalindrome(head);
    }

    private static boolean checkPalindrome(ListNd head) {
        if (head == null) {
            return true;
        }
        if (!checkPalindrome(head.next)) {
            return false;
        }
        if (head.val != palindromNode.val) {
            return false;
        }
        palindromNode = palindromNode.next;
        return true;
    }
}
