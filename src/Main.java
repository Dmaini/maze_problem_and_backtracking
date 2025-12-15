import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean[][] maze={
                {true,true,true},
                {true,true,true},
                {true,true,true}
        };
        int[][] array=new int[maze.length][maze[0].length];
        paths("",maze,0,0,1,array);

    }
    //different routes if we go in any four direction
    public static void paths(String p,boolean[][] maze,int row, int col,int count,int[][] array){
        //the base condition will be
        if (row== maze.length-1 && col==maze[0].length-1){
            array[row][col]=count;
            for (int[] elment: array){
                System.out.println(Arrays.toString(elment));
            }

            System.out.println(p);
            return;
        }
        if (!maze[row][col]){
            return;
        }
        maze[row][col]=false;
        array[row][col]=count;
        //to create the path for right
        if (row < maze.length-1){
            paths(p+'D',maze,row+1,col,count+1,array);
        }
        //to create the path in downward direction
        if (col<maze[0].length-1){
            paths(p+'R',maze,row,col+1,count+1,array);
        }
        //to create the path in left direction
        if (row>0){
            paths(p+'U',maze,row-1,col,count+1,array);
        }
        //to create the path in the up direction
        if (col>0){
            paths(p+'L',maze,row,col-1,count+1,array);
        }
        maze[row][col]=true;
        array[row][col]=0;
    }
}