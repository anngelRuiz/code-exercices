package logic.hackerRank.DataStructure.singlyLinkedListNode;

import logic.hackerRank.DataStructure.singlyLinkedListNode.SinglyLinkedListNode;

public class InsertNodeAtHead {

    static SinglyLinkedListNode insertNodeAtHead(SinglyLinkedListNode llist, int data) {
        SinglyLinkedListNode tempNode = new SinglyLinkedListNode(data);

        if(llist == null){
            return tempNode;
        }

        tempNode.next = llist;
        return tempNode;
    }

}

//https://www.hackerrank.com/challenges/insert-a-node-at-the-head-of-a-linked-list/problem?isFullScreen=true
