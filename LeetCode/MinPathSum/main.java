// import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
        // m = grid.length
        // n = grid[i].length
        // 1 < m, n <= 200
        // 0 <= grid[i][j] <= 200
        int[][] grid = new int[1+(int)(Math.random()*200)][1+(int)(Math.random()*200)];
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                grid[i][j] = (int)(Math.random()*200);
            }
        }
        int total = mathPathSum(grid);
        System.out.print(total);
	}
    public static int mathPathSum(int[][]grid){
        int[][] griddy = new int[grid.length][grid[0].length];
        griddy[0][0] = grid[0][0];
        for(int r = 1; r < griddy.length; r++){
            griddy[r][0] = griddy[r-1][0] + grid[r][0];
        }
        for(int c = 1; c < griddy[0].length; c++){
            griddy[c][0] = griddy[0][c-1] + grid[0][c];
        }
        for(int i = 1; i < griddy.length; i++){
            for(int j = 1; j < griddy[0].length; j++){
                griddy[i][j] = grid[i][j] + Math.min(griddy[i-1][j], griddy[i][j-1]);
            }
        }
        return griddy[grid.length-1][grid[0].length-1];
    }
}