import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		myStack stack = new myStack();

		System.out.println("Enter an equation");
		String eq = sc.nextLine();
		for(int i = 0; i < eq.length(); i++){
			String op = "" + eq.substring(i, i + 1);
			if(op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/")){
				stack.push(i);
			}
		}
		while(!stack.isEmpty()){
			int index = stack.pop();
			eq = eq.substring(0, index) + eq.substring(index + 1) + eq.substring(index, index + 1);
		}
		System.out.print("\nWahoo -> " + eq);
	}
}
