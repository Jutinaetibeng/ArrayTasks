import java.util.Scanner;

public class AsciiArt {
    public static void main(String... args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a character or symbol: ");
        char Symbol = input.next().charAt(0);

        char[][] array = new char[10][10];

        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                array[row][col] = ' ';
            }
        }

        
        array[0][4] = Symbol;

        
        for (int index = 3; index < 6; index++) {
            array[1][index] = Symbol;
        }

        
        for (int index = 2; index < 7; index++) {
            array[2][index] = Symbol;
        }

        
        for (int index = 1; index < 8; index++) {
            array[3][index] = Symbol;
        }

        
        for (int index = 0; index < 9; index++) {
            array[4][index] = Symbol;
        }

       
        for (int index = 1; index < 8; index++) {
            array[5][index] = Symbol;
        }

      
        for (int index = 2; index < 7; index++) {
            array[6][index] = Symbol;
        }

        
        for (int index = 3; index < 6; index++) {
            array[7][index] = Symbol;
        }

       
        array[8][4] = Symbol;

  
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                System.out.print(array[row][col]);
            }
            System.out.println();
        }


    }
}

