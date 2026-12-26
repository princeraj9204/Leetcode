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
 import java.math.BigInteger;
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        while(temp1 != null){
            sb1.append(temp1.val);
            temp1 = temp1.next;
        }
          while(temp2 != null){
            sb2.append(temp2.val);
            temp2 = temp2.next;
        }
        sb1.reverse();
        sb2.reverse();
        BigInteger a = new BigInteger(sb1.toString());
        BigInteger b = new BigInteger(sb2.toString());
        BigInteger res = a.add(b);
        ListNode ll = new ListNode(-1);
        ListNode curr = ll;
        String ans = res.toString();
       for(int i=ans.length()-1;i>=0;i--){
        int d = ans.charAt(i)-'0';
        curr.next = new ListNode(d);
        curr = curr.next;
       }
       return ll.next;
    }
}