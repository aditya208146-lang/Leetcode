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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode d = new ListNode(0);
        ListNode f = d;
        ListNode b = d;
        int cnt = 0;
        d.next = head;
        while(f!=null){
            f = f.next;
            cnt++;
            if(cnt > n+1){
                b = b.next;
            }
            if(f==null){
                b.next = b.next.next;
            }
        }
        return d.next;
    }
}