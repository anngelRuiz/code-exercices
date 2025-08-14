package logic.leetcode;

import java.util.Map;

public class NumIslands {

    public static void main(String[] args) {

    }

    public int numIslands(char[][] grid) {
        int countIslands = 0;
        int numRows = grid.length;
        int numColumns = grid[0].length;


        for(int i=0; i<numRows; i++){
            for(int j=0; j<numColumns; j++){
                if(grid[i][j] == '1'){
                    countIslands +=1;
                    bfs(grid, i , j);
                }
            }
        }
        return countIslands;
    }
    public void bfs(char[][] grid, int i, int j){
        if(i < 0 || i>= grid.length || j<0 || j>=grid[i].length || grid[i][j] == '0'){
            return;
        }

        grid[i][j] = '0';
        bfs(grid, i+1, j); // down
        bfs(grid, i-1, j); // up
        bfs(grid, i, j-1); // left
        bfs(grid, i, j+1); // right
    }

}
