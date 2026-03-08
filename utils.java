package ProjectItcs214;

public class utils {

    public static void printServiceList() {
        System.out.println("\n\t ~ Welcome To Library ~\n");
        System.out.println("** Choose Service from the above list ** ");
        System.out.println("- (1) adding book ");
        System.out.println("- (2) deleting book ");
        System.out.println("- (3) adding member ");
        System.out.println("- (4) deleting member ");
        System.out.println("- (5) checking if the book in the list ");
        System.out.println("- (6) checking if the member in the list ");
        System.out.println("- (7) issued book to member");
        System.out.println("- (8) return book ");
        System.out.println("- (9) print book details");
        System.out.println("- (10) check if book issued by other member");
        System.out.println("- (11) checking BookList if empty or not ");
        System.out.println("- (12) checking MemberList if empty or not ");
        System.out.println("- (13) checking BookList size ");
        System.out.println("- (14) checking MemberList size ");
        System.out.println("- (0) to exit the application ");
    }

    public static void printServiceList2() {
        System.out.println();
        System.out.println("** Choose Service from the above list ** ");
        System.out.println("- (1) adding book ");
        System.out.println("- (2) deleting book ");
        System.out.println("- (3) adding member ");
        System.out.println("- (4) deleting member ");
        System.out.println("- (5) checking if the book in the list ");
        System.out.println("- (6) checking if the member in the list ");
        System.out.println("- (7) issued book to member");
        System.out.println("- (8) return book ");
        System.out.println("- (9) print book details");
        System.out.println("- (10) check if book issued by other member");
        System.out.println("- (11) checking BookList if empty or not ");
        System.out.println("- (12) checking MemberList if empty or not ");
        System.out.println("- (13) checking BookList size ");
        System.out.println("- (14) checking MemberList size ");
        System.out.println("- (0) to exit the application ");
    }

    public static void printBookDetails(Book book) {
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        System.out.println("Book Details :");
        System.out.println("Title : " + book.getTitle());
        System.out.println("Author 1 : " + book.getAuthor1());
        System.out.println("Author 2 : " + book.getAuthor2());
        System.out.println("Publisher : " + book.getPublisher());
        System.out.println("Year Publication : " + book.getYearPublication());
        System.out.println("ISBN : " + book.getIsbn());
        System.out.println("Accession Number : " + book.getAccessionNum());
    }
}
