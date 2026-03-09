import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {

        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.println();
            System.out.println("----- МЕНЮ БІБЛІОТЕКИ -----");
            System.out.println("1. Додати нову книгу");
            System.out.println("2. Список усіх книг");
            System.out.println("3. Зареєструвати читача");
            System.out.println("4. Список усіх читачів");
            System.out.println("5. Видати книгу читачу");
            System.out.println("6. Повернути книгу в бібліотеку");
            System.out.println("7. Вийти з програми");
            System.out.println("8. Зберегти дані у файл");
            System.out.println("9. Завантажити дані з файлу");
            System.out.print("Ваш вибір: ");

            int userChoice = scanner.nextInt();
            scanner.nextLine();

            if (userChoice == 1)
            {
                System.out.print("Введіть назву книги: ");
                String bookTitle = scanner.nextLine();

                System.out.print("Введіть автора книги: ");
                String bookAuthor = scanner.nextLine();

                Book newBook = new Book(bookTitle, bookAuthor);
                library.addBook(newBook);
                System.out.println("Успішно додано!");
            }
            else if (userChoice == 2)
            {
                System.out.println();
                System.out.println("----- КНИГИ В НАЯВНОСТІ -----");
                for (int i = 0; i < library.getBooks().size(); i++) {
                    Book currentBook = library.getBooks().get(i);
                    System.out.println(i + ". " + currentBook.getTitle() + " (" + currentBook.getAuthor() + ") Доступна: " + currentBook.isAvailable());
                }
            }
            else if (userChoice == 3)
            {
                System.out.print("Введіть ім'я читача: ");
                String readerName = scanner.nextLine();

                Reader newReader = new Reader(readerName);
                library.addReader(newReader);
                System.out.println("Читача додано!");
            }
            else if (userChoice == 4)
            {
                System.out.println();
                System.out.println("----- ЗАРЕЄСТРОВАНІ ЧИТАЧІ -----");
                for (int i = 0; i < library.getReaders().size(); i++)
                {
                    Reader currentReader = library.getReaders().get(i);
                    System.out.println(i + ". " + currentReader.getName());
                }
            }
            else if (userChoice == 5)
            {
                System.out.print("Введіть номер читача: ");
                int readerIndex = scanner.nextInt();

                System.out.print("Введіть номер книги: ");
                int bookIndex = scanner.nextInt();

                Reader selectedReader = library.getReaders().get(readerIndex);
                Book selectedBook = library.getBooks().get(bookIndex);

                library.borrowBook(selectedReader, selectedBook);
                System.out.println("Книгу успішно видано!");
            }
            else if (userChoice == 6) {
                System.out.print("Введіть номер читача: ");
                int readerIndex = scanner.nextInt();

                System.out.print("Введіть номер книги: ");
                int bookIndex = scanner.nextInt();

                Reader selectedReader = library.getReaders().get(readerIndex);
                Book selectedBook = library.getBooks().get(bookIndex);

                library.returnBook(selectedReader, selectedBook);
                System.out.println("Книгу повернено!");
            }
            else if (userChoice == 7)
            {
                System.out.println("Вихід з системи");
                break;
            }
            else if (userChoice == 8)
            {
                try
                {
                    library.save("library_data.json");
                    System.out.println("Дані успішно збережено у файл library_data.json!");
                }
                catch (Exception e)
                {
                    System.out.println("Помилка при збереженні: " + e.getMessage());
                }
            }
            else if (userChoice == 9) {
                try
                {
                    library = Library.load("library_data.json");
                    System.out.println("Дані успішно завантажені з файлу!");
                }
                catch (Exception e)
                {
                    System.out.println("Помилка при завантаженні: " + e.getMessage());
                }
            }
        }
    }
}