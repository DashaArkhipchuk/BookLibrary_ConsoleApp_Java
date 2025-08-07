import com.library.main.ResourceSupplier;
import com.library.main.book.entity.Book;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResourceSupplierTest {
    @Test
    public void testGenerateProducts() {
        // Arrange
        ResourceSupplier resourceSupplier = new ResourceSupplier();

        // Act
        List<Book> products = resourceSupplier.generateProducts();

        // Assert
        assertEquals(15, products.size()); // Ensure that 15 products are generated

        // Check attributes of the first book
        Book firstBook = products.get(0);
        assertEquals("Title1", firstBook.getTitle());
        assertEquals("Author1", firstBook.getAuthor());
        assertEquals(1991, firstBook.getPublishYear());
        assertEquals("Genre1", firstBook.getGenre());
        assertEquals(12.99, firstBook.getPrice());

    }

    @Test
    public void testGetProducts() {
        // Arrange
        ResourceSupplier resourceSupplier = new ResourceSupplier();
        List<Book> expectedProducts = resourceSupplier.generateProducts(); // Generate the expected list of products

        // Act
        List<Book> actualProducts = resourceSupplier.getProducts();

        // Assert
        assertEquals(expectedProducts.size(), actualProducts.size()); // Ensure the size of the lists match

        // Ensure each book in the expected list is present in the actual list
        for (int i = 0; i < expectedProducts.size(); i++) {
            Book expectedBook = expectedProducts.get(i);
            Book actualBook = actualProducts.get(i);

            assertEquals(expectedBook.getTitle(), actualBook.getTitle());
            assertEquals(expectedBook.getAuthor(), actualBook.getAuthor());
            assertEquals(expectedBook.getPublishYear(), actualBook.getPublishYear());
            assertEquals(expectedBook.getGenre(), actualBook.getGenre());
            assertEquals(expectedBook.getPrice(), actualBook.getPrice());
        }
    }
}
