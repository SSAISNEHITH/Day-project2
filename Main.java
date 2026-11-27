import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int memberIdCounter = 1001;

        while (true) {

            System.out.println("\n==================================");
            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Book ID : ");
                    int bid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Book Name : ");
                    String bname = sc.nextLine();

                    System.out.print("Author : ");
                    String author = sc.nextLine();

                    System.out.print("Category : ");
                    String category = sc.nextLine();

                    System.out.print("Copies : ");
                    int copies = sc.nextInt();

                    library.addBook(new Book(
                            bid,
                            bname,
                            author,
                            category,
                            copies));

                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID : ");
                    library.searchBook(sc.nextInt());
                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Name : ");
                    String sname = sc.nextLine();

                    System.out.print("Contact : ");
                    String contact = sc.nextLine();

                    System.out.print("Department : ");
                    String dept = sc.nextLine();

                    System.out.print("Year : ");
                    int year = sc.nextInt();

                    library.registerMember(
                            new Student(
                                    memberIdCounter++,
                                    sname,
                                    contact,
                                    dept,
                                    year
                            ));

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Name : ");
                    String fname = sc.nextLine();

                    System.out.print("Contact : ");
                    String fcontact = sc.nextLine();

                    System.out.print("Department : ");
                    String fdept = sc.nextLine();

                    System.out.print("Designation : ");
                    String desig = sc.nextLine();

                    library.registerMember(
                            new Faculty(
                                    memberIdCounter++,
                                    fname,
                                    fcontact,
                                    fdept,
                                    desig
                            ));

                    break;

                case 6:
                    library.displayMembers();
                    break;

                case 7:

                    System.out.print("Enter Member ID : ");

                    LibraryMember member =
                            library.searchMember(
                                    sc.nextInt());

                    if (member != null)
                        member.displayMemberDetails();
                    else
                        System.out.println(
                                "Member Not Found");

                    break;

                case 8:

                    System.out.print(
                            "Member ID : ");
                    int mid = sc.nextInt();

                    System.out.print(
                            "Book ID : ");
                    int bookid = sc.nextInt();

                    library.issueBook(
                            bookid, mid);

                    break;

                case 9:

                    System.out.print(
                            "Member ID : ");
                    int rmid = sc.nextInt();

                    System.out.print(
                            "Book ID : ");
                    int rbid = sc.nextInt();

                    library.returnBook(
                            rbid, rmid);

                    break;

                case 10:
                    library.displayIssuedBooks();
                    break;

                case 11:
                    library.generateReport();
                    break;

                case 12:

                    System.out.println(
                            "Thank You!");
                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice.");
            }
        }
    }
}