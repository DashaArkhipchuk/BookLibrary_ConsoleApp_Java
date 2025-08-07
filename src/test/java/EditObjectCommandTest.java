import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.EditObjectCommand;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EditObjectCommandTest {
    @Test
    public void testExecute_InvalidArgumentFormat() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        BookRepository<Book> bookRepository = new BookRepository<>();
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        editObjectCommand.execute(bookRepository);

        // Assert
        assertEquals("Edit object\nInvalid argument format. Please provide a single book ID.\n", outContent.toString().replaceAll("\\R","\n"));
    }

    @Test
    public void testExecute_InvalidObjectIdFormat() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        BookRepository<Book> bookRepository = new BookRepository<>();
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        editObjectCommand.execute(bookRepository, "invalid_id");

        // Assert
        assertEquals("Edit object\nInvalid object ID format. Please provide a valid integer ID.\n", outContent.toString().replaceAll("\\R","\n"));
    }

    @Test
    public void testExecute_InvalidObjectIdOutOfRange() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        editObjectCommand.execute(bookRepository,  "2");

        // Assert
        assertEquals("Edit object\nInvalid object ID. Please provide a valid ID within the range of 1 to 1.\n", outContent.toString().replaceAll("\\R","\n"));
    }

    @Test
    public void testExecute_EditTitleField() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("title\nNew Title\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new title:\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals("New Title", bookRepository.getBookStorage().get(0).getTitle());
    }

    @Test
    public void testExecute_EditAuthorField() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("author\nNew Author\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new author:\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals("New Author", bookRepository.getBookStorage().get(0).getAuthor());
    }

    @Test
    public void testExecute_EditPublishYearField() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("publish year\n2023\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new year of publishing:\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals(2023, bookRepository.getBookStorage().get(0).getPublishYear());
    }

    @Test
    public void testExecute_InvalidYearFormat() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("publish year\nInvalidYear\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new year of publishing:\nInvalid year format. Please provide a valid integer.\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals(2022, bookRepository.getBookStorage().get(0).getPublishYear()); // Ensure the publish year remains unchanged
    }

    @Test
    public void testExecute_EditGenreField() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("genre\nNew Genre\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new genre:\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals("New Genre", bookRepository.getBookStorage().get(0).getGenre());
    }

    @Test
    public void testExecute_EditPriceField() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("price\n15.5\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new price:\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals(15.5, bookRepository.getBookStorage().get(0).getPrice());
    }

    @Test
    public void testExecute_InvalidPriceFormat() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("price\nInvalidPrice\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nEnter the new price:\nInvalid price format. Please provide a valid double value.\nObject #1 successfully edited.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals(10.0, bookRepository.getBookStorage().get(0).getPrice()); // Ensure the price remains unchanged
    }

    @Test
    public void testGetDescription() {
        // Arrange
        String description = "Edit object";
        EditObjectCommand editObjectCommand = new EditObjectCommand(description);

        // Act
        String actualDescription = editObjectCommand.getDescription();

        // Assert
        assertEquals(description, actualDescription);
    }

    @Test
    public void testExecute_InvalidFieldName() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        EditObjectCommand editObjectCommand = new EditObjectCommand("Edit object");

        // Act
        System.setIn(new ByteArrayInputStream("invalidFieldName\n".getBytes()));
        editObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals("Edit object\nEditing Object #1:\nTitle: Title 1\nAuthor: Author 1\nPublish year: 2022\nGenre: Genre 1\nPrice: 10.0\nChoose the field name you want to edit:\nInvalid field name. Provide a valid name\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals("Title 1", book.getTitle()); // Ensure the book object remains unchanged
    }

}
