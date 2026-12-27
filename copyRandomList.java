/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    private void insertbetween(Node head){
        Node temp = head;
        while(temp != null){
            Node nextelement = temp.next;
            Node copy = new Node(temp.val);
            temp.next = copy;
            copy.next = nextelement;
            temp = nextelement;
        }
    }
    private void connectrandompointers(Node head){
        Node temp = head;
        while(temp!=null){
            Node element = temp.next;
            if(temp.random !=null){
                element.random = temp.random.next;
            }
            else{
                element.random = null;
            }
            temp = temp.next.next;
        }
    }
    private Node extract(Node head){
        Node dummy = new Node(-1);
        Node res = dummy;
        Node temp = head;
        while(temp!=null){
            res.next = temp.next;
            res = res.next;
            temp.next =  temp.next.next;
            temp = temp.next;
        }
        return dummy.next;
    }
    public Node copyRandomList(Node head) {
        insertbetween(head);
        connectrandompointers(head);
        return extract(head);
    }
}
