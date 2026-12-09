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
    public ListNode mergeNodes(ListNode head) {
        ListNode hea = head.next;
        if(hea==null)return hea;
        ListNode temp = hea;

        int sum = 0;
        while(temp.val!=0){
            sum+=temp.val;
            temp = temp.next;

        }
        hea.val = sum;
        hea.next = mergeNodes(temp);
        return hea;
    }
}