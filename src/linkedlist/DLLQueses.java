package linkedlist;

import java.util.ArrayList;

import static linkedlist.MyLinkedList.*;

public class DLLQueses {

    static Node reverseDLL(Node head){
        Node temp =  head;
        while(temp.next != null){
            Node next = temp.next;
            temp.next = temp.prev; temp.prev = next;
            temp = next;
        }
        temp.next = temp.prev; temp.prev = null;
        return temp;
    }
    static Node reverseDLLx(Node head){
        Node temp =  head;
        Node prev = temp.prev, next = temp.next;
        while(temp.next != null){
            temp.next = prev; temp.prev = next;
            temp = next;
            prev = temp.prev; next = temp.next;
        }
        temp.next = prev; temp.prev = next;
        return temp;
    }

    static int DLLToNumberInReverse(Node head){
        int ans = 0; int i = 1;
        while(head != null){
            ans += (head.data * i);
            i *= 10; head = head.next;
        }
        return ans;
    }
    static Node numberToDLLInReverse(int num){
        Node head = new Node((num % 10));
        num = num / 10; Node temp = head;
        while(num > 0){
            int r = num % 10;
            temp.next = new Node(r,null,temp);
            temp = temp.next; num = num / 10;
        }
        return head;
    }

    static Node addTwoLLs(Node head1, Node head2){
        Node temp1 = head1, temp2 = head2;
        Node dummyNode = new Node(-1);
        Node temp = dummyNode;
        int carry = 0;
        while(temp1 != null || temp2 != null){
            int sum = carry;
            if(temp1 != null) sum += temp1.data;
            if(temp2 != null) sum += temp2.data;
            temp.next = new Node(sum % 10);
            carry = sum / 10; temp = temp.next;
            if(temp1 != null) temp1 = temp1.next;
            if(temp2 != null)temp2 = temp2.next;
        }
        if(carry > 0) temp.next = new Node(carry);
        return dummyNode.next;
    }

    static Node oddEvenTogether(Node head){
        if(head == null || head.next == null) return head;
        Node odd = head, even = head.next;
        ArrayList<Integer> list = new ArrayList<>();
        while(odd.next != null && odd.next.next != null){
            list.add(odd.data);
            odd = odd.next.next;
        }
        if(odd != null) list.add(odd.data);
        while(even.next != null && even.next.next != null){
            list.add(even.data);
            even = even.next.next;
        }
        if(even != null) list.add(even.data);
        Node temp = head; int i = 0;
        while(temp != null){
            temp.data = list.get(i);
            temp = temp.next; i++;
        }
        return head;
    }
    static Node oddEvenTogetherBetter(Node head){
        if(head == null || head.next == null) return head;
        Node odd = head, even = head.next, evenHead = head.next;
        while(even != null && even.next != null){
            odd.next = odd.next.next;
            even.next = odd.next.next;
            odd = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }

    static Node sortZeroOneTwo(Node head){
        if(head == null || head.next == null) return head;
        Node dummy1 = new Node(-1); Node refDummy1 = dummy1;
        Node dummy2 = new Node(-1); Node refDummy2 = dummy2;
        Node dummy3 = new Node(-1); Node refDummy3 = dummy3;
        Node temp = head;
        while(temp != null){
            if(temp.data == 0){
                dummy1.next = temp;
                dummy1 = dummy1.next;
            }
            if(temp.data == 1){
                dummy2.next = temp;
                dummy2 = dummy2.next;
            }
            if(temp.data == 2){
                dummy3.next = temp;
                dummy3 = dummy3.next;
            }
            temp = temp.next;
        }
        if(refDummy2.next != null) {
            dummy1.next = refDummy2.next;
            dummy2.next = refDummy3.next;
        }
        else dummy1.next = refDummy3.next;
        head = refDummy1.next;
        return head;
    }

    static Node removeNthNodeFromEnd(Node head, int nth){
        if(head == null) return null;
        int length = lengthOfLinkedList(head);
        if(nth > length) return head;
        if(nth == length) return head.next;
        int newNth = length - nth - 1;
        Node temp = head;
        while(newNth != 0){
            temp = temp.next;
            newNth--;
        }
        temp.next = temp.next.next;
        return head;
    }
    static Node removeNthNodeFromEndOpt(Node head, int nth){
        if(head == null) return null;
        Node fast = head, slow = head;
        int i = nth;
        while(i > 0){
            fast = fast.next;
            i--;
        }
        if(fast == null) return head.next;
        while(fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    static Node reverseLL(Node head){
        if(head == null || head.next == null) return head;
        Node ref1 = null, ref2 = null;
        Node temp = head;
        while(temp.next != null){
            ref2 = temp.next;
            temp.next = ref1;
            ref1 = temp;
            temp = ref2;
        }
        temp.next = ref1;
        return temp;
    }
    static Node reverseLLRecursive(Node currentNode){
        if(currentNode == null || currentNode.next == null) return currentNode;
        Node newHead = reverseLLRecursive(currentNode.next);
        Node next = currentNode.next;
        next.next = currentNode;
        currentNode.next = null;
        return newHead;
    }

    static Node deleteDuplicates(Node head) {
        if(head.next == null || head == null) return head;
        while(head.data != head.next.data){
            head = head.next;
        }
        Node temp = head;
        while(temp.next != null){
            if (temp.data == temp.next.data){
                temp.next = temp.next.next;
            }
            temp = temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int[] l1 = {3,5}; int[] l2 = {4,5,9,9};
        Node head = arrayToLinkedList(arr);
//        Node head = arrayToDLL(arr);
//        printLinkedList(head);
//        System.out.println();

//        Node head1 = arrayToDLL(l1);
//        Node head2 = arrayToDLL(l2);
//        Node ansHead = addTwoLLs(head1, head2);
//        head = reverseDLL(head);

//        Node ansHead = oddEvenTogether(head);
//        Node ansHead = oddEvenTogetherBetter(head);
//        Node ansHead = sortZeroOneTwo(head);
//        Node ansHead = removeNthNodeFromEnd(head, 2);
//        Node ansHead = removeNthNodeFromEndOpt(head, 6);
//        Node ansHead = reverseLL(head);
        Node ansHead = reverseLLRecursive(head);
        printLinkedList(ansHead);
    }
}
