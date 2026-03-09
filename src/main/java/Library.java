import com.google.gson.Gson;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public List<Book> getBooks()
    {
        return books;
    }

    public List<Reader> getReaders()
    {
        return readers;
    }

    public void addBook(Book book)
    {
        books.add(book);
    }

    public void removeBook(Book book)
    {
        books.remove(book);
    }

    public void addReader(Reader reader)
    {
        readers.add(reader);
    }

    public void removeReader(Reader reader)
    {
        readers.remove(reader);
    }

    public void borrowBook(Reader reader, Book book)
    {
        reader.takeBook(book);
    }

    public void returnBook(Reader reader, Book book)
    {
        reader.returnBook(book);
    }

    public void sortBooks()
    {
        books.sort(new Comparator<Book>()
        {
            @Override
            public int compare(Book b1, Book b2) {
                return b1.getTitle().compareTo(b2.getTitle());
            }
        });
    }
    public void save(String path) throws IOException
    {
        sortBooks();
        Gson gson = new Gson();
        try (FileWriter writer = new FileWriter(path))
        {
            gson.toJson(this, writer);
        }
    }

    public static Library load(String path) throws IOException
    {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(path))
        {
            return gson.fromJson(reader, Library.class);
        }
    }
}