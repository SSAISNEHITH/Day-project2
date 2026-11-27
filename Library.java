import java.util.*;

public class Library extends LibraryOperations {

    ArrayList<Book> books = new ArrayList<>();

    ArrayList<LibraryMember> members = new ArrayList<>();

    HashMap<Integer, Book> bookMap = new HashMap<>();

    LinkedHashMap<Integer, IssueRecord> issueMap =
            new LinkedHashMap<>();

    HashSet<Integer> issuedBooks = new HashSet<>();

    int recordCounter = 1;

    @Override
    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Duplicate Book ID.");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    @Override
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        int unavailable = 0;

        for (Book book : books) {

            System.out.println("-------------------");
            System.out.println(book);

            if (book.getAvailableCopies() == 0) {
                unavailable++;
            }
        }

        System.out.println("\nTotal Books : " + books.size());
        System.out.println("Unavailable Books : " + unavailable);
    }

    public void registerMember(LibraryMember member) {

        for (LibraryMember m : members) {

            if (m.getMemberId() == member.getMemberId()) {
                System.out.println("Member ID already exists.");
                return;
            }
        }

        members.add(member);

        System.out.println("Member Registered Successfully.");
    }

    public void displayMembers() {

        for (LibraryMember member : members) {

            member.displayMemberDetails();
            System.out.println();
        }
    }

    public LibraryMember searchMember(int id) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == id) {
                return member;
            }
        }

        return null;
    }

    public void searchBook(int id) {

        Book book = bookMap.get(id);

        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book Not Found.");
        }
    }

    @Override
    public void issueBook(int bookId, int memberId) {

        Book book = bookMap.get(bookId);

        LibraryMember member = searchMember(memberId);

        if (book == null) {
            System.out.println("Book Not Found.");
            return;
        }

        if (member == null) {
            System.out.println("Member Not Found.");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available.");
            return;
        }

        book.setAvailableCopies(
                book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                recordCounter++,
                memberId,
                bookId,
                "ISSUED"
        );

        issueMap.put(record.getRecordId(), record);

        issuedBooks.add(bookId);

        System.out.println("Book Issued Successfully!");
    }

    @Override
    public void returnBook(int bookId, int memberId) {

        boolean found = false;

        for (IssueRecord record : issueMap.values()) {

            if (record.getBookId() == bookId &&
                    record.getMemberId() == memberId &&
                    record.getStatus().equals("ISSUED")) {

                record.setStatus("RETURNED");

                Book book = bookMap.get(bookId);

                book.setAvailableCopies(
                        book.getAvailableCopies() + 1);

                found = true;

                break;
            }
        }

        if (!found) {
            System.out.println("No Active Issue Record Found.");
            return;
        }

        boolean stillIssued = false;

        for (IssueRecord record : issueMap.values()) {

            if (record.getBookId() == bookId &&
                    record.getStatus().equals("ISSUED")) {

                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBooks.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
    }

    public void displayIssuedBooks() {

        for (IssueRecord record : issueMap.values()) {

            if (record.getStatus().equals("ISSUED")) {

                Book book =
                        bookMap.get(record.getBookId());

                System.out.println("-------------------");
                System.out.println("Member ID : "
                        + record.getMemberId());

                System.out.println("Book ID : "
                        + record.getBookId());

                System.out.println("Book Name : "
                        + book.getBookName());

                System.out.println("Status : "
                        + record.getStatus());
            }
        }
    }

    public void generateReport() {

        int availableCopies = 0;
        int activeIssues = 0;

        for (Book book : books) {
            availableCopies +=
                    book.getAvailableCopies();
        }

        for (IssueRecord record : issueMap.values()) {

            if (record.getStatus().equals("ISSUED")) {
                activeIssues++;
            }
        }

        System.out.println("\n===== LIBRARY REPORT =====");

        System.out.println("Total Books : "
                + books.size());

        System.out.println("Total Members : "
                + members.size());

        System.out.println("Active Issues : "
                + activeIssues);

        System.out.println("Total Available Copies : "
                + availableCopies);

        System.out.println("\nUnavailable Books:");

        for (Book book : books) {

            if (book.getAvailableCopies() == 0) {

                System.out.println(
                        book.getBookName()
                );
            }
        }
    }
}