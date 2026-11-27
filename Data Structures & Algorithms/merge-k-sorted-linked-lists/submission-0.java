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
        if(lists.length == 0){
            return null;
        }
        if(lists.length == 1){
            return lists[0];
        }
        return mergeKLists(lists, 0, lists.length-1);
    }

    ListNode mergeKLists(ListNode[] lists, int left, int right){
        if(left == right){
            return lists[left];
        }
        int mid = left +(right-left)/2;
        ListNode leftNode = mergeKLists(lists, left, mid);
        ListNode rightNode = mergeKLists(lists, mid+1, right); 
        return mergeNode(leftNode, rightNode);        
    }

    ListNode mergeNode(ListNode leftNode, ListNode rightNode){
        if(leftNode == null) {
            return rightNode;
        }
        if(rightNode == null) {
            return leftNode;
        }        
        ListNode root = null;
        ListNode current = null;
        while(leftNode != null && rightNode != null){
            ListNode selected; 
            if(leftNode.val <= rightNode.val){
                selected =  leftNode;
                leftNode = leftNode.next;
            } else {
                selected =  rightNode;
                rightNode = rightNode.next;
            }
            if(root == null){
              root = selected; 
            }else{
              current.next = selected;
            }
            current = selected;
        }
        if(leftNode != null){
           current.next = leftNode; 
        }

        if(rightNode != null){
           current.next = rightNode;  
        }
        return root;
    }

}
