
//   Definition for singly-linked list.
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class A {

    public static void main(String[] args) {
        ListNode ln = new ListNode();

    }
    public ListNode removeElements(ListNode head, int val) {
        if (head != null) {
            while (head.val == val) {
                head = head.next;
            }

            if (head != null) {

                ListNode temp = head;
                ListNode pre = head;

                while (temp != null) {
                    if (temp.val == val) {
                        pre.next = temp.next;
                    }
                    pre = temp;
                    temp = temp.next;
                }
            }
        }

        return head;
    }
}
