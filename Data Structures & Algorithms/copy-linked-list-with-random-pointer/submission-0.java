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
        Map<Node, Node> pointerMap = new HashMap<>();

        int i = 0;
        for (Node temp = head; temp != null; temp = temp.next) {
            pointerMap.put(temp, new Node(temp.val));
        }

        // now we have the nodes map and each copy

        for (Node temp = head; temp != null; temp = temp.next) {
            Node copy = pointerMap.get(temp);
            copy.next = pointerMap.get(temp.next);
            copy.random = pointerMap.get(temp.random);
        }
        return pointerMap.get(head);
    }
}
