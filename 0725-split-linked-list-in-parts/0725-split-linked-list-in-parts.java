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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode arr[] = new ListNode[k];
        ListNode temp = head;
        int size=0;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        int len = size/k;
        int extra = size%k;
        temp = head;
        for(int i=0;i<k && temp!=null;i++){
            arr[i] = temp;
            int partSize = len+(extra>0 ? 1:0);
            if(extra > 0){
                extra--;
            }
            for(int j=1;j<partSize;j++){
                temp = temp.next;
            }
            ListNode next = temp.next;
            temp.next = null;
            temp = next;
        }
        return arr;
    }
}