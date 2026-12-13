
import java.util.Scanner;

public class AirlineReservation {
    public static void main(String... args) {
        Scanner input = new Scanner(System.in);

        char[][] array = new char[5][4];

        String header = """
                ==============================
                AIRLINE RESERVATION SYSTEM
                ==============================
                """;

        String body = """
                Flights from Abuja
                1. Lagos SC101
                2. Port Harcourt SC202
                3. Akwa Ibom SC303
                """;

        System.out.println(header);
        System.out.println(body);
        System.out.print("Choose your destination: ");
        int userPrompt = input.nextInt();

        switch (userPrompt) {
            case 1 -> {
                String oneHeader = "Flight: SC101 Destination: Lagos";
                System.out.println(oneHeader);

                for (int row = 0; row < array.length; row++) {
                    for (int col = 0; col < array[row].length; col++) {
                        array[row][col] = '0';
                    }
                }

                for (int row = 0; row < array.length; row++) {
                    System.out.print("Row " + (row + 1) + " ");
                    for (int col = 0; col < array[row].length; col++) {
                        System.out.print(array[row][col] + " ");
                    }
                    System.out.println();
                }

                System.out.print("Enter row number: ");
                int row = input.nextInt();

                System.out.print("Enter seat number: ");
                int col = input.nextInt();

                int userRow = row - 1;
                int userCol = col - 1;

                if (userRow >= 0 && userRow < 5 && userCol >= 0 && userCol < 4) {
                    if (array[userRow][userCol] == '0') {
                        array[userRow][userCol] = 'X';
                        System.out.println("Seat reserved successfully!");
                    } else {
                        System.out.println("This seat is already reserved!");
                    }
                } else {
                    System.out.println("Invalid seat selection!");
                }

                System.out.println(oneHeader);
                for (int roww = 0; roww < array.length; roww++) {
                    System.out.print("Row " + (roww + 1) + " ");
                    for (int coll = 0; coll < array[roww].length; coll++) {
                        System.out.print(array[roww][coll] + " ");
                    }
                    System.out.println();
                }
            }

            case 2 -> {
                String twoHeader = "Flight: SC202 Destination: Port Harcourt";
                System.out.println(twoHeader);

                for (int row = 0; row < array.length; row++) {
                    for (int col = 0; col < array[row].length; col++) {
                        array[row][col] = '0';
                    }
                }

                for (int row = 0; row < array.length; row++) {
                    System.out.print("Row " + (row + 1) + " ");
                    for (int col = 0; col < array[row].length; col++) {
                        System.out.print(array[row][col] + " ");
                    }
                    System.out.println();
                }

                System.out.print("Enter row number: ");
                int row = input.nextInt();

                System.out.print("Enter seat number: ");
                int col = input.nextInt();

                int userRow = row - 1;
                int userCol = col - 1;

                if (userRow >= 0 && userRow < 5 && userCol >= 0 && userCol < 4) {
                    if (array[userRow][userCol] == '0') {
                        array[userRow][userCol] = 'X';
                        System.out.println("Seat reserved successfully!");
                    } else {
                        System.out.println("This seat is already reserved!");
                    }
                } else {
                    System.out.println("Invalid seat selection!");
                }

                System.out.println(twoHeader);
                for (int roww = 0; roww < array.length; roww++) {
                    System.out.print("Row " + (roww + 1) + " ");
                    for (int coll = 0; coll < array[roww].length; coll++) {
                        System.out.print(array[roww][coll] + " ");
                    }
                    System.out.println();
                }
            }

            case 3 -> {
                String threeHeader = "Flight: SC303 Destination: Enugu";
                System.out.println(threeHeader);

                for (int row = 0; row < array.length; row++) {
                    for (int col = 0; col < array[row].length; col++) {
                        array[row][col] = '0';
                    }
                }

                for (int row = 0; row < array.length; row++) {
                    System.out.print("Row " + (row + 1) + " ");
                    for (int col = 0; col < array[row].length; col++) {
                        System.out.print(array[row][col] + " ");
                    }
                    System.out.println();
                }

                System.out.print("Enter row number: ");
                int row = input.nextInt();

                System.out.print("Enter seat number: ");
                int col = input.nextInt();

                int userRow = row - 1;
                int userCol = col - 1;

                if (userRow >= 0 && userRow < 5 && userCol >= 0 && userCol < 4) {
                    if (array[userRow][userCol] == '0') {
                        array[userRow][userCol] = 'X';
                        System.out.println("Seat reserved successfully!");
                    } else {
                        System.out.println("This seat is already reserved!");
                    }
                } else {
                    System.out.println("Invalid seat selection!");
                }

                System.out.println(threeHeader);
                for (int roww = 0; roww < array.length; roww++) {
                    System.out.print("Row " + (roww + 1) + " ");
                    for (int coll = 0; coll < array[roww].length; coll++) {
                        System.out.print(array[roww][coll] + " ");
                    }
                    System.out.println();
                }
            }

            default -> System.out.println("Invalid Input");
        }


    }
}

