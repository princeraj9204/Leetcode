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
        ListNode temp = head;
        int size = 0;
        while(temp != null){
            temp = temp.next;
            size++;
        }
        if(size == n){
            head = head.next;
            return head;
        }
        int idx = size-n;
        int i = 1;
        ListNode pre = head;
        while(i < idx){
            pre = pre.next;
            i++;
        }
        pre.next = pre.next.next;
        return head;
    }
}