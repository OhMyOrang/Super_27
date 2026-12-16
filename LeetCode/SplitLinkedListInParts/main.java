import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
        ListNode a = new ListNode(-1);
        for(int i = 0; i < 10; i++){
            ListNode temp = new ListNode(1+(int)(Math.random()*10));
            a.setNext(temp);
        }
        splitListToParts(a, 1+(int)(Math.random()*10));
    }
    public static ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] arr = new ListNode[k];
        int length = 0;
        ListNode count = head;
        while(count != null){
            length++;
            count = count.next;
        }
        count = head;
        int listSize = length / k;
        int listExtra = length % k;
        for(int i = 0; i < arr.length; i++){
            arr[i] = count;
            for(int j = 0; j < listSize; j++){
                count = count.next;
            }
        }
        boolean 
        if(listExtra != 0){
            if(count.next != null){
                count = count.next;
            }
            listExtra--;
        }
        if(count != null){
            ListNode temp = count.next;
            count.next = null;
            count = temp;
        }
        return arr;
    }
}