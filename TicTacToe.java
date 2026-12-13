import java.util.Arrays;
import java.util.Scanner;
public class TicTacToe{

    public static char[][] xAndO(char[][] board){
    Scanner input = new Scanner(System.in);
    int[][] secondBoard = new int [board.length][board.length];
    System.out.print("Choose symbol: ");
    char userOne = input.next().charAt(0);
    System.out.print("Choose symbol: ");
    char userTwo = input.next().charAt(0);
    
    int count = 0;
    do {
    int number = 1;


    System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
    System.out.println("--+---+---");
    System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
    System.out.println("--+---+---");
    System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);

    
    System.out.print("Enter position: ");
    int position = input.nextInt();
    
    for(int index = 0;  index <= board.length; index++){
        for (int counter = 0; counter <= board.length; counter++){
}



if (position == board[index][counter] ){
        board[index][counter] = position;
            
    }
}
  


        
}while(count != 9);
            
            
        return board;
        
    }

    public static void main(String[] args){
        char[][] board = {
                    {'1','2','3'},{'4','5','6'},{'7','8','9'}
                        };
        Arrays.deepToString(xAndO(board));
}

}
