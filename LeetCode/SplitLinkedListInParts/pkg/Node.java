package pkg;
import java.util.Scanner;
import java.util.Random;

public class ListNode{
    public int val;
    public ListNode next;
    ListNode() {}
    ListNode(int x){
        val = x;
        next = null;
    }
    setNext(ListNode n){
        next = n;
    }
}