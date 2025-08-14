package logic.hackerRank.DataStructure.singlyLinkedListNode;

import logic.hackerRank.DataStructure.singlyLinkedListNode.SinglyLinkedListNode;

public class MergeNodes {

    static SinglyLinkedListNode mergeLists(SinglyLinkedListNode head1, SinglyLinkedListNode head2) {
        SinglyLinkedListNode dummy = new SinglyLinkedListNode();
        SinglyLinkedListNode tail = dummy;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                tail.next = head1;
                head1 = head1.next;
            } else {
                tail.next = head2;
                head2 = head2.next;
            }
            tail = tail.next;
        }

        tail.next = (head1 != null) ? head1 : head2;

        return dummy.next;
    }

}


///https://www.hackerrank.com/challenges/merge-two-sorted-linked-lists/problem?isFullScreen=true