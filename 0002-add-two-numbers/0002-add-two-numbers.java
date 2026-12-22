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

        if(l1 == null && l2 == null )return null;

        int Sum = l1.val + l2.val;
        int carry = Sum /10;

        ListNode headSum = new ListNode(Sum%10);
        ListNode tempNode = headSum;

        ListNode temp1 = l1.next;
        ListNode temp2 = l2.next;


        while(temp1 != null  || temp2 != null || carry != 0){
            
            int sum = carry;

            if(temp1 != null)
            sum += temp1.val;

            if(temp2 != null)
            sum += temp2.val;

            carry = sum/10;
    
            ListNode temp = new ListNode(sum%10);

            tempNode.next = temp;
            tempNode = tempNode.next;

            if(temp1 != null) temp1 = temp1.next;
            if(temp2 != null) temp2 = temp2.next;
        }
         return headSum;
    }
}