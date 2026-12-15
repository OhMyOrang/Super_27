// import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

// public class ListNode{
//     int val;
//     ListNode next;
//     ListNode(int x){
//         val = x;
//         next = null;
//     }
// }

class main {
	public static void main(String args[]) {
        ListNode a;
        ListNode b;
    }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        while(a != null){
            while(b != null){
                if(a == b){
                    return a.val;
                }
                b = b.next;
            }
            a = a.next;
        }
        return 0;
    }
}