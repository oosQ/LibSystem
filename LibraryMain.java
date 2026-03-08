package ProjectItcs214;

import java.util.Scanner;
public class LibraryMain {
    public static void main(String[] args) {

        // Declare Scanner and Library System object
        Scanner kbd = new Scanner(System.in);
        LibrarySystem library = new LibrarySystem();

        // The Library Services Page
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

        //ask the user to enter service number
        int input;
        System.out.println("\n ~ Enter Service Num : ");
        // create while loop
        boolean check = false;

        while (!check){

            input = kbd.nextInt();
            // switch case of each service
            switch (input){
                case 1:
                    System.out.println("Book title : ");
                    kbd.nextLine();
                    String title = kbd.nextLine();

                    System.out.println("author 1 : ");
                    String a1 = kbd.nextLine();

                    System.out.println("author 2 : ");
                    String a2 = kbd.nextLine();

                    System.out.println("Publisher : ");
                    String pub = kbd.nextLine();

                    System.out.println("Year publication :");
                    int year = kbd.nextInt();

                    System.out.println("ISBN \" Note That ISBN must be 13 digit \" : ");
                    String isbn = kbd.next();

                    System.out.println("accessionNum : ");
                    int acc = kbd.nextInt();

                    // create new book object and store the new input value
                    Book newBook = new Book(title,a1,a2,pub,year,isbn,acc);
                    library.addBook(newBook);
                    break;

                case 2:
                    System.out.println("Enter accession number :");
                    long acc1 = kbd.nextLong();
                    library.deleteBook(acc1);
                    break;

                case 3:
                    System.out.println("Enter First name :");
                    String fn = kbd.next();

                    System.out.println("Enter Last name : ");
                    String ln = kbd.next();

                    System.out.println("CPR :");
                    long cpr = kbd.nextLong();

                    System.out.println("Gender : ");
                    char gen = kbd.next().charAt(0);

                    System.out.println("Telephone : ");
                    String tel = kbd.next();

                    LibMember newMember = new LibMember(fn,ln,gen,cpr,tel);
                    library.addMember(newMember);
                    break;

                case 4:
                    System.out.println("Enter the CPR of member want to remove : ");
                    long c = kbd.nextLong();
                    library.deleteMember(c);
                    break;

                case 5:
                    System.out.println("Enter Book accession number : ");
                    long acc5 = kbd.nextLong();
                    if (library.searchBook(acc5) != -1)
                        System.out.println("The Book Found !");
                    else
                        System.out.println("The Book Not Found");
                    break;

                case 6:
                    System.out.println("Enter Member CPR : ");
                    long c5 = kbd.nextLong();
                    if (library.searchMember(c5) != -1)
                        System.out.println("The Member Found !");
                    else
                        System.out.println("The Member Not Found");
                    break;

                case 7:
                    System.out.println("Enter Accession num:");
                    long acc2 = kbd.nextLong();
                    System.out.println("Enter CPR :");
                    long c2 = kbd.nextLong();
                    library.issueBook(acc2,c2);
                    break;

                case 8:
                    System.out.println("Enter accession num of book you want to return : ");
                    long acc3 = kbd.nextLong();
                    library.returnBook(acc3);
                    break;

                case 9:
                    System.out.println("Enter The CPR : ");
                    long c3 = kbd.nextLong();
                    library.printBooksIssued(c3);
                    break;

                case 10:
                    System.out.println("Enter Book accession Number of the book");
                    long acc4 = kbd.nextLong();
                    library.isBookIssued(acc4);
                    break;

                case 11:
                    System.out.println(library.isEmptyBooksList());
                    break;

                case 12:
                    System.out.println(library.isEmptyMembersList());
                    break;

                case 13:
                    System.out.println("BookList size : "+library.sizeBooksList());
                    break;

                case 14:
                    System.out.println("MemberList size : "+library.sizeMembersList());
                    break;

                case 0:
                    check = true;
                    break;

                default:
                    System.out.println("Please make sure you enter the correct number  !\n");
            }
            if (!check){
                System.out.println();
                System.out.println("** Choose Service from the above list ** ");
                System.out.println("- (1) adding book ");
                System.out.println("- (2) deleting book ");
                System.out.println("- (3) adding member ");
                System.out.println("- (4) deleting member ");
                System.out.println("- (5) search for specific book ");
                System.out.println("- (6) search for specific member ");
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

        }
    }
}
