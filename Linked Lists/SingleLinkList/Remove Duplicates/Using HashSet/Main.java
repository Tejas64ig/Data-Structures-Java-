// 


static Node removeDuplicates(Node head) {

    if (head == null) {
    return null;
}
    HashSet<Integer> seen = new HashSet<>();

    Node temp = head;
    Node prev = null;

    while (temp != null) {

        if (seen.contains(temp.data)) {

            prev.next = temp.next;   // just remove its connection by changing its prev ones address

        } else {
            seen.add(temp.data);
            prev = temp;
        }

        temp = temp.next;
    }
    return head;
}
