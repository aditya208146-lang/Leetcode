
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode d = new ListNode(0);
        d.next = head;

        ListNode mov = head;
        ListNode fol = d;
        int duplicate = Integer.MIN_VALUE;

        while (mov != null) {
            if (mov.next != null && mov.val == mov.next.val) {
                duplicate = mov.val;
                fol.next = mov.next.next;
                mov = mov.next.next;
            }
            else if (mov.val == duplicate) {
                fol.next = mov.next;
                mov = mov.next;
            }
            else {
                fol = mov;
                mov = mov.next;
            }
        }

        return d.next;
    }
}
