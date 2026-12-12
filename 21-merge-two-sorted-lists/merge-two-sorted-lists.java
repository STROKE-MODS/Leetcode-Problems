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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null)
        {
            if(list2==null)
            return list1;
            else
            return list2;
        }
        else if(list2==null)
        {
            if(list1==null)
            return list2;
            else
            return list1;
        }
        else
        {
            ListNode temp1 = list1;
            ListNode temp2 = list2;
            ListNode dummy = new ListNode(10);
            ListNode td = dummy;
            while(temp1!=null && temp2!=null)
            {
                if(temp1.val>=temp2.val)
                {
                    td.next = temp2;
                    td = td.next;
                    temp2 = temp2.next;
                }
                else if(temp2.val>temp1.val)
                {
                    td.next = temp1;
                    td = td.next;
                    temp1 = temp1.next;
                }
            }
            if(temp1==null && temp2!=null)
            {
                td.next = temp2;
            }
            else if(temp2==null && temp1!=null)
            {
                td.next = temp1;
            }
            return dummy.next;
        }
    }
}