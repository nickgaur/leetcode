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
    static ListNode mergeTwoLists(ListNode list1, ListNode list2){
        if(list1 == null){
            return list2;
        }
        if(list2 == null){
            return list1;
        }
        ListNode curr1 = list1;
        ListNode curr2 = list2;
        ListNode dummy = new ListNode(-1);
        ListNode head = dummy;
        while(curr1 != null && curr2 != null){
            if(curr1.val < curr2.val){
                dummy.next = curr1;
                curr1 = curr1.next;
            }
            else{
                dummy.next = curr2;
                curr2 = curr2.next;
            }
            dummy = dummy.next;
        }
        while(curr1 != null){
            dummy.next = curr1;
            curr1 = curr1.next;
            dummy = dummy.next;
        }
        while(curr2 != null){
            dummy.next = curr2;
            curr2 = curr2.next;
            dummy = dummy.next;
        }
        return head.next;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        int n = lists.length;
        if(n == 0){
            return null;
        }
        if(n == 1){
            return lists[0];
        }
        ListNode head = mergeTwoLists(lists[0], lists[1]);
        for(int i = 2 ; i < n; i++){
            head = mergeTwoLists(head, lists[i]);
        }
        return head;
        
    }
}