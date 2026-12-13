
import java.util.Scanner;

public class SevenSegment {

    public static char[][] sevenSegment(String number) {

        char[][] display = new char[5][4];


        for (int row = 0; row < display.length; row++) {
            for (int col = 0; col < display[row].length; col++) {
                display[row][col] = ' ';
            }
        }


        if (number.charAt(0) == '1') {
            display[0][1] = '#';
            display[0][2] = '#';
        }


        if (number.charAt(1) == '1') {
            display[1][3] = '#';
        }


        if (number.charAt(2) == '1') {
            display[3][3] = '#';
        }


        if (number.charAt(3) == '1') {
            display[4][1] = '#';
            display[4][2] = '#';
        }


        if (number.charAt(4) == '1') {
            display[3][0] = '#';
        }


        if (number.charAt(5) == '1') {
            display[1][0] = '#';
        }


        if (number.charAt(6) == '1') {
            display[2][1] = '#';
            display[2][2] = '#';
        }

        return display;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter 8-bit segment code: ");
        String number = input.next();

        if (number.length() == 8 && number.matches("[01]{8}")) {

            char[][] result = sevenSegment(number);

            for (int row = 0; row < result.length; row++) {
                for (int col = 0; col < result[row].length; col++) {
                    System.out.print(result[row][col]);
                }

                if (row == 4 && number.charAt(7) == '1') {
                    System.out.print(".");
                }

                System.out.println();
            }

        } else {
            System.out.println("Enter exactly 8 binary digits.");
        }


    }
}

