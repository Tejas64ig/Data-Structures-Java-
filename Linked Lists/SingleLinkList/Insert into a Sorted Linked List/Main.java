static Node sortedInsert(Node head, int data) {

    Node newNode = new Node(data);

    if (head == null || data <= head.data) {
        newNode.next = head;
        return newNode;
    }

    Node temp = head;

    while (temp.next != null && temp.next.data < data) {
        temp = temp.next;
    }

    newNode.next = temp.next;
    temp.next = newNode;

    return head;
}
