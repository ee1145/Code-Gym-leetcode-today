/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
/*
 * Algorithm: 双指针，pA 走完 A 换走 B，pB 走完 B 换走 A；两人总步数相同，同时到达交点或同时到 null
 *
 * Example: A:      4 → 1 ↘
 *                          8 → 4 → 5
 *          B:  5 → 6 → 1 ↗
 *
 * Step 1. pA = headA, pB = headB
 *
 * Step 2. pA != pB 时一起走一步；走到 null 就换到另一条链表的头
 *         步   pA      pB
 *         0    4       5
 *         1    1       6
 *         2    8       1
 *         3    4       8
 *         4    5       4
 *         5    null→5  5
 *         6    6       null→4
 *         7    1       1
 *         8    8       8      ← pA == pB，相遇
 *
 * Step 3. 返回 pA
 *         边界：不相交时两人同时走到 null
 *               例: A = 2→6→4，B = 1→5 → 各走 5 步后都是 null → 返回 null
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // step 1: 两个指针从各自的头出发
        ListNode pA = headA;
        ListNode pB = headB;

        // step 2: 没相遇就一直走
        while (pA != pB) {
            if (pA == null) {
                pA = headB;        // 走完了，换到另一条
            } else {
                pA = pA.next;        // 没走完，往下走一步
            }

            if (pB == null) {
                pB = headA;
            } else {
                pB = pB.next;
            }
        }

        // step 3: 相遇点（不相交时就是 null）
        return pA;
    }
}