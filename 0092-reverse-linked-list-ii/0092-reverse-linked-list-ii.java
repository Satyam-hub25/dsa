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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        List<Integer> list=new ArrayList<>();
        ListNode temp=head;
        //adding values inlist;
        while(temp!=null){
           list.add(temp.val);
           temp=temp.next;
        }
        //revers subpart of list 
        Collections.reverse(list.subList(left-1,right));
        int i=0;
        //reassgin strt value in temp 
        temp=head;
        while(temp!=null){
            temp.val=list.get(i++);
            temp=temp.next;
        }
        //temp is assgined in head already
        return head;
    }
}