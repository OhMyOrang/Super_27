import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		myQueue[] queues = new myQueue[10];
		for(int i = 0; i < queues.length; i++){
			queues[i] = new myQueue();
		}
		ArrayList<Integer> arr = new ArrayList<Integer>();
		for(int i = 0; i < 20; i++){
			arr.add((int)(Math.random() * 100));
		}
		int greatest = arr.get(0);
		for(int i = 0; i < arr.size(); i++){
			if(arr.get(i) > greatest){
				greatest = arr.get(i);
			}
		}

		printArr(arr);

		for(int i = 1; i <= greatest; i*=10){
			
			for(int j = 0; j < arr.size(); j++){
				queues[(arr.get(j) / i) % 10].enqueue(arr.remove(j));
				j--;
			}
			for(int j = 0; j < queues.length; j++){
				while(!queues[j].isEmpty()){
					arr.add(queues[j].dequeue());
				}
			}
		}
		printArr(arr);
	}

	public static void printArr(ArrayList<Integer> arr){
		for(int i = 0; i < arr.size(); i++){
			System.out.print(arr.get(i) + " ");
		}
		System.out.println();
	}
}
