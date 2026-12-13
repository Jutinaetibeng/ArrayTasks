
import java.util.Scanner;

public class ContactManagmentSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] name = new String[100];
        String[] number = new String[100];
        String[] email = new String[100];

        int count = 0;

        String display = """
                1. Add Contact
                2. Display Contact
                3. View Contact Detail
                4. Exit
                """;

        while (true) {
            System.out.println("===============================");
            System.out.println("     Contact Management        ");
            System.out.println("===============================");
            System.out.println(display);

            System.out.print("Choose an option: ");
            int userInput = input.nextInt();
            input.nextLine();

            switch (userInput) {
                case 1:
                    if (count < name.length) {
                        System.out.print("Enter Name: ");
                        String userName = input.nextLine();
                        name[count] = userName;

                        System.out.print("Enter Contact: ");
                        String userContact = input.nextLine();
                        number[count] = userContact;

                        System.out.print("Enter Email: ");
                        String userEmail = input.nextLine();
                        email[count] = userEmail;

                        count++;

                        System.out.println("Contact added successfully!");
                    } else {
                        System.out.println("Contact list is full!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No contacts available!");
                    } else {
                        for (int index = 0; index < count; index++) {
                            System.out.println((index + 1) + ". " + name[index]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter name: ");
                    String userDetails = input.nextLine();

                    boolean found = false;

                    for (int index = 0; index < count; index++) {
                        if (userDetails.equalsIgnoreCase(name[index])) {
                            System.out.println("Name: " + name[index]);
                            System.out.println("Phone Number: " + number[index]);
                            System.out.println("Email: " + email[index]);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Contact not found!");
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid input!");
            }
        }
    }
}

