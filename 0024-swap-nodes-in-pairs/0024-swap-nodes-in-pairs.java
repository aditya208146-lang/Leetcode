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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode con = dummy;
        ListNode temp = dummy.next;
        ListNode nex;
        while(temp!=null && temp.next!=null){
            ListNode prev = temp;
            ListNode cur = prev.next;
            if(cur!=null){
                nex = cur.next;
                cur.next = prev;
                prev.next = nex;
                con.next = cur;
                temp = nex;
                con = prev;
            }
            
        }
        return dummy.next;
    }
}