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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null || k == 0){
            return head;
        }
        int size = 1;
        ListNode temp = head;
        while(temp.next != null){
            temp = temp.next;
            size++;
        }
        k = k%size;
        if(k == 0){
            return head;
        }
        temp.next = head;
        int a = size-k;
        ListNode tail = head;
        for(int i=1;i<a;i++){
            tail = tail.next;
        }
        ListNode ans = tail.next;
        tail.next = null;
        return ans;
    }
}