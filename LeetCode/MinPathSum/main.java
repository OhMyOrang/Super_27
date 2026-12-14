// import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
        m = grid.length
        n = grid[i].length
        1 < m, n <= 200
        0 <= grid[i][j] <= 200
	}
    public static int mathPathSum(int[][]grid){
        int[][] griddy = new int[grid.length][grid[0].length];
        int total = 0;
        for(int i = 1; i < grid.length; i++){
            griddy[i] = griddy[i] + griddy[i-1];
        }
    }
}