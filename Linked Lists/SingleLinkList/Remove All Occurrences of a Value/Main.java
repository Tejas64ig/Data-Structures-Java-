
static Node deleteAll(Node head, int target) {
  
    while (head != null && head.data == target) {
        head = head.next;
    }

    Node temp = head;

  while (temp != null && temp.next != null) {

        if (temp.next.data == target) {
            temp.next = temp.next.next;
        } else {
            temp = temp.next;
        }
    }

    return head;
}
