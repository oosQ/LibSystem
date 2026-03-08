package ProjectItcs214;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LibraryMain {
    public static void main(String[] args) {
        // [1] Declare Scanner and Library System object
        Scanner kbd = new Scanner(System.in);
        LibrarySystem library = new LibrarySystem();

        // [2] List Library Services
        utils.printServiceList();

        // [3] Ask the user to enter service number
        int input = 0;
        System.out.println("\n ~ Enter Service Num : ");

        // [4] Switch case to perform the service that user want and loop until the user
        boolean check = false;
        while (!check) {
            try {
                input = kbd.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                kbd.nextLine();
                continue;
            }
            switch (input) {
                case 1:
                    try {
                        System.out.println("Book title : ");
                        kbd.nextLine();
                        String title = kbd.nextLine();

                        System.out.println("author 1 : ");
                        String a1 = kbd.nextLine();

                        System.out.println("author 2 : ");
                        String a2 = kbd.nextLine();

                        System.out.println("Publisher name : ");
                        String pub = kbd.nextLine();

                        System.out.println("Year publication (YYYY) :");
                        int year = kbd.nextInt();
                        if (year < 1000 || year > 2026) {
                            System.out.println("Invalid year. Year must be between 1000 and 2026.");
                            kbd.nextLine();
                            break;
                        }

                        System.out.println("ISBN (ISBN must be 13 digit) : ");
                        String isbn = kbd.next();
                        if (isbn.length() != 13) {
                            System.out.println("Invalid ISBN. ISBN must be exactly 13 digits.");
                            break;
                        }

                        System.out.println("Accession Number (NNNN) : ");
                        int acc = kbd.nextInt();
                        if (acc < 1001) {
                            System.out.println("Invalid accession number. Must be >= 1001.");
                            break;
                        }

                        // create new book object and store the new input value
                        Book newBook = new Book(title, a1, a2, pub, year, isbn, acc);
                        library.addBook(newBook);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter valid data.");
                        kbd.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Enter accession number :");
                        long acc1 = kbd.nextLong();
                        library.deleteBook(acc1);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Enter First name :");
                        String fn = kbd.next();

                        System.out.println("Enter Last name : ");
                        String ln = kbd.next();

                        System.out.println("CPR :");
                        long cpr = kbd.nextLong();

                        System.out.println("Gender (M/F) : ");
                        char gen = kbd.next().toUpperCase().charAt(0);
                        if (gen != 'M' && gen != 'F') {
                            System.out.println("Invalid gender. Please enter M or F.");
                            break;
                        }

                        System.out.println("Telephone : ");
                        String tel = kbd.next();

                        LibMember newMember = new LibMember(fn, ln, gen, cpr, tel);
                        library.addMember(newMember);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter valid data.");
                        kbd.nextLine();
                    }
                    break;

                case 4:
                    try {
                        System.out.println("Enter the CPR of member want to remove : ");
                        long c = kbd.nextLong();
                        library.deleteMember(c);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 5:
                    try {
                        System.out.println("Enter Book accession number : ");
                        long acc5 = kbd.nextLong();
                        if (library.searchBook(acc5) != -1)
                            System.out.println("The Book Found !");
                        else
                            System.out.println("The Book Not Found");
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 6:
                    try {
                        System.out.println("Enter Member CPR : ");
                        long c5 = kbd.nextLong();
                        if (library.searchMember(c5) != -1)
                            System.out.println("The Member Found !");
                        else
                            System.out.println("The Member Not Found");
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 7:
                    try {
                        System.out.println("Enter Accession num:");
                        long acc2 = kbd.nextLong();
                        System.out.println("Enter CPR :");
                        long c2 = kbd.nextLong();
                        library.issueBook(acc2, c2);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 8:
                    try {
                        System.out.println("Enter accession num of book you want to return : ");
                        long acc3 = kbd.nextLong();
                        library.returnBook(acc3);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 9:
                    try {
                        System.out.println("Enter The CPR : ");
                        long c3 = kbd.nextLong();
                        library.printBooksIssued(c3);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 10:
                    try {
                        System.out.println("Enter Book accession Number of the book");
                        long acc4 = kbd.nextLong();
                        library.isBookIssued(acc4);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number.");
                        kbd.nextLine();
                    }
                    break;

                case 11:
                    System.out.println(library.isEmptyBooksList());
                    break;

                case 12:
                    System.out.println(library.isEmptyMembersList());
                    break;

                case 13:
                    System.out.println("BookList size : " + library.sizeBooksList());
                    break;

                case 14:
                    System.out.println("MemberList size : " + library.sizeMembersList());
                    break;

                case 0:
                    check = true;
                    break;

                default:
                    System.out.println("Please make sure you enter the correct number  !\n");
            }
            if (!check) {
                utils.printServiceList2();
                System.out.println("\n ~ Enter Service Num : ");
            }
        }
    }
}
