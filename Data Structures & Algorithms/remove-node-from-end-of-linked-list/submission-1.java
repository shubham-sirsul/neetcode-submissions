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
    public int ListSize(ListNode head,int size){
        if(head==null) return size;
        size++;
        return ListSize(head.next,size);
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        int size = ListSize(head,0);
        int pos = size - n;
        int idx =0;

        if(n==size) return head.next;
        
        ListNode temp = head;
        while(temp!=null){
            if(idx == pos-1){
                temp.next = temp.next.next;
                break;
            }
            idx++;
            temp =temp.next;
        }
        

        return head;

    }
}
