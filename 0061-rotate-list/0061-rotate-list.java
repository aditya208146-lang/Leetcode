class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if(head == null || head.next == null || k == 0)
            return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode mov = head;
        ListNode end = null;

        int n = 0;
        while(mov != null) {
            if(mov.next == null) {
                end = mov;
            }
            mov = mov.next;
            n++;
        }
        k = k % n;

        if(k == 0)
            return head;

        mov = head;
        int cnt = 1;

        while(cnt < n - k) {
            mov = mov.next;
            cnt++;
        }
        ListNode temp = mov.next;

        mov.next = null;
        end.next = head;

        dummy.next = temp;

        return dummy.next;
    }
}