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
        if(head==null || head.next==null) return head;
        ListNode h= head;
        ListNode mid =head.next;
        ListNode n = mid.next;
        head.next= null;
        while(mid!=null){
         mid.next = h;
         h=mid;
         mid=n;

          if (n!=null)n=n.next;
        }
        return h;
    }
}
