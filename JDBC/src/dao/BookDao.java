package dao;

import model.Book;
import java.util.List;

public interface BookDao {
    Book addBook(Book book);
    Book getById(int id);
    List<Book> getAll();
    boolean update(Book book);
    boolean delete(int id);
}
