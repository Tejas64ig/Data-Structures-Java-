static Node mergeSorted(Node a, Node b) {

    Node newnode = new Node();
    Node temp = newnode;

    while (a != null && b != null) {

        if (a.data <= b.data) {
            temp.next = a;
            a = a.next;
        } else {
            temp.next = b;
            b = b.next;
        }

        temp = temp.next;
    }

    if (a != null) {
        temp.next = a;
    } else {
        temp.next = b;
    }

    return newnode.next;
}
