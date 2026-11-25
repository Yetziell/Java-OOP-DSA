public class IntSLList {
    protected IntSLLNode head, tail;
    public IntSLList() {
        head = tail = null;
    }
    public boolean isEmpty() {
        return head == null;
    }
    public void addToHead(int el) {
        head = new IntSLLNode(el, head);
        if (tail == null)
            tail = head;
    }
    public void addToTail(int el) {
        if (!isEmpty()) {
            tail.next = new IntSLLNode(el);
            tail = tail.next;
        } else
            head = tail = new IntSLLNode(el);
    }
    public int deleteFromHead() {
        int el = head.info;
        if (head == tail) // if only one node on the list;
            head = tail = null;
        else
            head = head.next;
        return el;
    }
    public int deleteFromTail() {
        int el = tail.info;
        if (head == tail) // if only one node on the list;
            head = tail = null;
        else {
            IntSLLNode tmp;
            for (tmp = head; tmp.next != tail; tmp = tmp.next);
            tail = tmp;
            tail.next = null;
        }
        return el;
    }
    public void printAll() {
        for (IntSLLNode tmp = head; tmp != null; tmp = tmp.next)
            System.out.print(tmp.info + " ");
        System.out.println();
    }
    public boolean isInList(int el) {
        IntSLLNode tmp;
        for (tmp = head; tmp != null && tmp.info != el; tmp = tmp.next);
        return tmp != null;
    }
    public void delete(int el) {
        if (head != null) // if non-empty list
            if (head == tail && el == head.info) // if only one
                head = tail = null; // node on the list
            else if (el == head.info) // if more than one node on the list
                head = head.next; // and el is in the head node
            else { // if more than one node in the list
                IntSLLNode pred, tmp;
                for (pred = head, tmp = head.next; tmp != null && !(tmp.info == el); pred = pred.next, tmp = tmp.next);
                if (tmp != null) { // if el was not found "tmp" will be null
                    pred.next = tmp.next;
                    if (tmp == tail) // if the node to be deleted was the tail
                        tail = pred;
                }
            }
    }
    public void deleteAll() {
        while (!isEmpty()) {
            delete(head.info);
        }
    }

}
