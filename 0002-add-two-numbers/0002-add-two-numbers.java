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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode curr = l1;
        ListNode curr2 = l2;
        int currSum = curr.val + curr2.val;
        int carry = currSum >= 10 ? 1 : 0;
        ListNode head = new ListNode(currSum % 10 );
        ListNode res = head;
        curr = curr.next;
        curr2 = curr2.next;
        while (curr != null && curr2 != null) {
            currSum = curr.val + curr2.val + carry;
            carry = currSum >= 10 ? 1 : 0;
            res.next = new ListNode(currSum % 10);
            curr = curr.next;
            curr2 = curr2.next;
            res = res.next;
        }
        while(curr != null){
            currSum = curr.val + carry;
            carry = currSum >= 10 ? 1 : 0;
            res.next = new ListNode(currSum % 10);
            curr = curr.next;
            res = res.next;
        }
        while(curr2 != null){
            currSum = curr2.val + carry;
            carry = currSum >= 10 ? 1 : 0;
            res.next = new ListNode(currSum % 10);
            curr2 = curr2.next;
            res = res.next;
        }
        if(carry > 0){
            res.next = new ListNode(1);
        }
        return head;
    }
}