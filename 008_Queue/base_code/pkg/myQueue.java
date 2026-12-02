package pkg;
import java.util.Scanner;

public class myQueue {	
	/*  FIRST IN FIRST OUT  */
	Node head;
	Node tail;

	/* 
		Postcondition: The top will be null.
	*/
	public myQueue() {
		head = null;
		tail = null;
	}

	/*
		Adds a node to the end of the queue
	*/
	public void enqueue(int data){
		if(isEmpty()){
			head = new Node(data);
			tail = head;
		} else {
			Node tempNode = new Node(data);
			tail.setNext(tempNode);
			tail = tempNode;
		}
	}

	/*
		Removes a node from the front of the queue
	*/
	public int dequeue(){
		if(!isEmpty()){
			int data = head.getData();
			head = head.getNext();
			return data;
		}
		return -1;
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		if(head == null){
			return true;
		}
		return false;
	}

	/* 
		Returns the value of the frontmost element
	*/
	public int front(){
		return head.getData();
	}

	/*
		Returns the value at the end of the queue
	*/
	public int back(){
		return tail.getData();
	}

}
