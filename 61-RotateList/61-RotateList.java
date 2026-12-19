// Last updated: 19/12/2026, 21:45:58
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        ListNode fake = new ListNode(-1), slow = fake, fast = fake;
        fake.next = head;
        int len = 0;
        while(fast.next != null){  
            fast = fast.next; len++;
        }
        if(len == 0) return null; 
        k %= len;
        for(int i=0; i<len-k; i++) 
            slow = slow.next;
        
        fast.next = fake.next;      
        fake.next = slow.next;
        slow.next = null;
        
        return fake.next; 
    }
}