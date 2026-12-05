import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                choice = 0;
                continue;
            }

            if (choice == 1) {
                addItem(library, scanner);
            } else if (choice == 2) {
                addMember(library, scanner);
            } else if (choice == 3) {
                borrowItem(library, scanner);
            } else if (choice == 4) {
                returnItem(library, scanner);
            } else if (choice == 5) {
                library.listCatalog();
            } else if (choice == 6) {
                library.printReport();
            } else if (choice == 7) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Not ready yet or invalid choice.");
            }

        } while (choice != 7);

        scanner.close();
    }


    private static void addMember(Library library, Scanner scanner) {
        try {
            System.out.print("Member id: ");
            String id = scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Max allowed: ");
            int max = Integer.parseInt(scanner.nextLine());

            library.addMember(new Member(id, name, max));
            System.out.println("Member added.");
        } catch (NumberFormatException e) {
            System.out.println("Max allowed must be a number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid data: " + e.getMessage());
        }
    }
    private static void addItem(Library library, Scanner scanner) {
        try {
            System.out.println("Kind: 1. Book  2. Magazine  3. DVD");
            System.out.print("Enter kind: ");
            int kind = Integer.parseInt(scanner.nextLine());

            System.out.print("Title: ");
            String title = scanner.nextLine();

            if (kind == 1) {
                System.out.print("Author: ");
                String author = scanner.nextLine();
                System.out.print("Pages: ");
                int pages = Integer.parseInt(scanner.nextLine());
                library.addItem(new Book(title, author, pages));
            } else if (kind == 2) {
                System.out.print("Issue number: ");
                int issue = Integer.parseInt(scanner.nextLine());
                library.addItem(new Magazine(title, issue));
            } else if (kind == 3) {
                System.out.print("Runtime minutes: ");
                int runtime = Integer.parseInt(scanner.nextLine());
                library.addItem(new DVD(title, runtime));
            } else {
                System.out.println("Invalid kind.");
                return;
            }

            System.out.println("Item added.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid data: " + e.getMessage());
        }
    }


    private static void borrowItem(Library library, Scanner scanner) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine();
        System.out.print("Item id: ");
        String itemId = scanner.nextLine();

        try {
            library.borrowItem(memberId, itemId);
            System.out.println("Borrowed " + itemId + " to " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    private static void returnItem(Library library, Scanner scanner) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine();
        System.out.print("Item id: ");
        String itemId = scanner.nextLine();

        try {
            library.returnItem(memberId, itemId);
            System.out.println("Returned " + itemId + " from " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }
}