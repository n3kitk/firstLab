import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class LibraryTest {

    @Test
    void addTest() {
        Library library = new Library();
        Book book = new Book("Кобзар", "Тарас Шевченко");

        library.addBook(book);

        Assertions.assertEquals(1, library.getBooks().size());
    }

    @Test
    void statusTest() {
        Book book = new Book("Java", "Author");

        Assertions.assertTrue(book.isAvailable());
    }

    @Test
    void readerTest() {
        Reader reader = new Reader("Микита");

        Assertions.assertEquals("Микита", reader.getName());
    }

    @Test
    void takeTest() {
        Reader reader = new Reader("Вадим");
        Book book = new Book("Жага до життя", "Джек Лондон");

        reader.takeBook(book);

        Assertions.assertFalse(book.isAvailable());
    }

    @Test
    void returnTest() {
        Reader reader = new Reader("Вадим");
        Book book = new Book("Жага до життя", "Джек Лондон");

        reader.takeBook(book);
        reader.returnBook(book);

        Assertions.assertTrue(book.isAvailable());
    }

    @Test
    void listTest() {
        Reader reader = new Reader("Вадим");
        Book book = new Book("Жага до життя", "Джек Лондон");

        reader.takeBook(book);

        Assertions.assertEquals(1, reader.getBorrowedBooks().size());
    }

    @Test
    void libraryTest() {
        Library library = new Library();
        Reader r1 = new Reader("Олексій");
        Reader r2 = new Reader("Аня");

        library.addReader(r1);
        library.addReader(r2);

        Assertions.assertEquals(2, library.getReaders().size());
    }

    @Test
    void equalsTest() {
        Book b1 = new Book("Test", "Author");
        Book b2 = new Book("Test", "Author");

        Assertions.assertEquals(b1, b2);
    }

    @Test
    void errorTest() {
        Reader r1 = new Reader("Reader 1");
        Reader r2 = new Reader("Reader 2");
        Book book = new Book("Title", "Author");

        r1.takeBook(book);

        Assertions.assertThrows(IllegalStateException.class, () -> {
            r2.takeBook(book);
        });
    }
    @Test
    void testSaveWithMock() throws java.io.IOException {
        class LibraryMock extends Library {
            public boolean isSaved = false;

            @Override
            public void save(String path) {
                this.isSaved = true;
            }
        }
        LibraryMock mock = new LibraryMock();

        mock.save("test.json");

        Assertions.assertTrue(mock.isSaved);
    }
}