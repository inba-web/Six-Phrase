import dao.BookDao;
import dao.BookDaoImpl;
import model.Book;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDao bookDao = new BookDaoImpl();

        while (true) {
            System.out.println("\n========== LIBRARY MANAGEMENT ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.println("\nEnter Book Title: ");
                    String title = sc.nextLine();

                    System.out.println("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.println("Enter Published Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Book Theme: ");
                    String theme = sc.nextLine();

                    Book newBook = new Book(title, author, year, theme);
                    bookDao.addBook(newBook);

                    System.out.println("\n🚀 Book Added Successfully!");
                    break;

                case 2:
                    System.out.println("\n📚 All Books:");
                    List<Book> books = bookDao.getAll();
                    for (Book b : books) {
                        System.out.println(b);
                    }
                    break;

                case 3:
                    System.out.println("\nEnter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.println("Enter New Author: ");
                    String newAuthor = sc.nextLine();

                    System.out.println("Enter New Year: ");
                    int newYear = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Theme: ");
                    String newTheme = sc.nextLine();

                    Book updatedBook = new Book(newTitle, newAuthor, newYear, newTheme);
                    updatedBook.setId(updateId);

                    bookDao.update(updatedBook);
                    System.out.println("\n✨ Book Updated Successfully!");
                    break;

                case 4:
                    System.out.println("\nEnter Book ID to Delete: ");
                    int deleteId = sc.nextInt();
                    bookDao.delete(deleteId);

                    System.out.println("\n❌ Book Deleted Successfully!");
                    break;

                case 5:
                    System.out.println("\nThank you for using Library System. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("\n⚠ Invalid Choice. Try Again.");
            }

        }
    }
}
java -cp "out:lib/postgresql-42.7.8.jar" App