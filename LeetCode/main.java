// import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		System.out.print(generate(5));
	}
    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> arr = new ArrayList<List<Integer>>();
        for(int i = 0; i < numRows; i++){
            arr.add(new ArrayList<Integer>());
        }
        arr.get(0).add(1);
		if(numRows > 2){
			arr.get(1).add(1);
			arr.get(1).add(1);
		}
        for(int i = 2; i < numRows; i++){
            for(int j = 0; j < arr.get(i-1).size() + 1; j++){
                if(j == 0 || j == arr.get(i-1).size()){
                    arr.get(i).add(1);
                } else {
					// int temp = arr.get(i-1).get(j); //<<<<<<
                    arr.get(i).add(arr.get(i-1).get(j-1) + arr.get(i-1).get(j));
                }
            }
        }
        return arr;
    }

}
