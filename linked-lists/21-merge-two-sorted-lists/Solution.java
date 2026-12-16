// LeetCode 21. Merge Two Sorted Lists
//
// You are given the heads of two sorted linked lists list1 and list2.
// Merge the two lists into one sorted list. The list should be made by splicing together
// the nodes of the first two lists. Return the head of the merged linked list.
//
// Constraints: 0 <= nodes in each list <= 50; -100 <= Node.val <= 100;
//              both list1 and list2 are sorted in non-decreasing order.
//
// Approach: Iterative merge — compare the two heads, splice the smaller node onto the tail,
//           then attach whichever list remains once the other runs out
// Time: O(m + n) — each node is visited at most once
// Space: O(1) — nodes are re-linked in place, no new nodes are allocated

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }

        if (list2 == null) {
            return list1;
        }

        ListNode head;
        if (list1.val < list2.val) {
            head = list1;
            list1 = list1.next;
        } else {
            head = list2;
            list2 = list2.next;
        }

        ListNode current = head;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }

        current.next = (list1 != null) ? list1 : list2;
        return head;
    }
}
