// Last updated: 19/12/2026, 21:43:03
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode();
        ListNode dh = dummy;
        while(head!=null){
            if(head.val!=val){
                dh.next = head;
                dh=dh.next;
            }
            head = head.next;
        }
        dh.next = null;
        return dummy.next;
    }
}