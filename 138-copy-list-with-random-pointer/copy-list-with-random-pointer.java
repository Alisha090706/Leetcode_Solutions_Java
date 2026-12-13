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
    public Node copyRandomList(Node head) {
        Node curr = head;
        HashMap<Node, Node> map = new HashMap<>();
        while(curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }
        curr = head;
        while(curr != null) {
            Node copy = map.get(curr);
            Node next = map.get(curr.next);
            Node random = map.get(curr.random);
            copy.next = next;
            copy.random = random;
            curr = curr.next;
        }
        return map.get(head);

    }
}