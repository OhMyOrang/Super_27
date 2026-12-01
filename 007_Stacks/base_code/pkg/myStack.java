package pkg;
import java.util.Scanner;

public class myStack {
	/*  LAST IN FIRST OUT  */
	Node top;

	/* 
		Postcondition: The top will be null.
	*/
	public myStack() {
		top = null;
	}

	/*
		Insert a new Node on top of the stack
	*/
	public void push(int data){
		Node temp = top;
		top = new Node(data);
		top.setNext(temp);
	}

	/*
		Removes the top node of the stack
	*/
	public int pop(){
		int temp = top.getData();
		top = top.getNext();
		return temp;
	}

	/*
		Returns the top value of the stack. Doesn't pop. 
	*/
	public int peek(){
		return top.getData();
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		if(top == null){
			return true;
		}
		return false;
	}
}
