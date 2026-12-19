// Last updated: 19/12/2026, 21:44:04
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode s=head;
        ListNode f=head;
        if(head==null || head.next==null){
            return false;
        }
        while(f!=null && f.next!=null){
            f=f.next.next;
            s=s.next;
            if(s==f){
                return true;
            }
        }
        return false;
        
    }
}