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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->a.val-b.val);
        for(int i=0;i<lists.length;i++){
            if(lists[i]!=null){
            pq.offer(lists[i]);
            }
        }
        if(pq.size()==0 || pq.peek()==null){
            return null;
        }
        ListNode returnList = pq.poll();
        ListNode iterator = returnList;
        if(iterator.next!=null){
        pq.offer(iterator.next);
        }
        while(!pq.isEmpty()){
            iterator.next = pq.poll();
            iterator = iterator.next;
            if(iterator.next!=null){
                pq.offer(iterator.next);
            }
        }
        return returnList;

    }
}