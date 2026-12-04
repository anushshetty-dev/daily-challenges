class Solution {
    Node removeDuplicates(Node head) {
        if (head == null) return null;

        Node curr = head;
        while (curr.next != null) {
            if (curr.data == curr.next.data) {
                // Skip the duplicate node
                curr.next = curr.next.next;
            } else {
                // Move forward when values differ
                curr = curr.next;
            }
        }
        return head;
    }
}