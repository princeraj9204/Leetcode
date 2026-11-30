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
    public ListNode deleteDuplicates(ListNode head) {
      ListNode temp = new ListNode(0);
      ListNode prev = temp;
      temp.next = head;
      ListNode curr = head;
      while(curr != null){
        if(curr.next != null && curr.val == curr.next.val){
            int v = curr.val;
            while(curr != null && v == curr.val){
                curr = curr.next;
            }
            prev.next = curr;
        }else {
            prev = curr;
            curr = curr.next;
        }
      }
      return temp.next;
    }
}