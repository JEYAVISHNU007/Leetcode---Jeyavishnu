// Last updated: 19/12/2026, 21:42:56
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
    public ListNode reverseList(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        ListNode Nes = curr;
        while(curr!=null){
            Nes=Nes.next;
            curr.next=prev;
            prev=curr;
            curr=Nes;
        }
        return prev;
    }
}