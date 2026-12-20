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
    public ListNode detectCycle(ListNode head) {
        if(cyclelen(head)==-1) return null;
        int k = cyclelen(head);
        ListNode first = head;
        ListNode second = head;
        for(int i=0;i<k;i++) second = second.next;
        while(first!=second){
            first = first.next;
            second = second.next;
        }
        return first;
    }
    public int cyclelen(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow){
                ListNode tmp = slow;
                int len = 0;
                do{
                    tmp = tmp.next;
                    len++;
                }while(tmp!=slow);
                return len;
            }
        }
        return -1;
    }
}