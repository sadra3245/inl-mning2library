package models;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import se.yrgo.models.Book;
import se.yrgo.models.BookCatalog;
import se.yrgo.models.BookNotFoundException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class BookCatalogTest {

    private BookCatalog bc;
    private Book book1;

    public BookCatalogTest() {
        bc = new BookCatalog();
        book1 = new Book(1, "Learning Java", "", "", "", 0);
        bc.addBook(book1);
    }

    //G
    @Test
    public void testAddABook() {
        assertEquals(1, bc.getNumberOfBooks());
    }


    @Test
    public void testFindBook() {
        try {
            assertSame(book1, bc.findBook("Learning Java"));
        } catch (BookNotFoundException e) {
            {
                throw new RuntimeException(e);
            }
        }


    }

    @Test
    public void testFindBookIgnoringCase() {
        assertEquals("Learning Java", book1.getTitle());
    }

    @Test
    public void testFindBookWithExtraSpaces() throws BookNotFoundException {
        String spaceTitle = " Learning Java  ";
        Book foundbook = bc.findBook(spaceTitle);
        assertEquals(book1.getTitle(), foundbook.getTitle());
    }

    @Test
    public void testFindBookThatDoesntExist() throws BookNotFoundException {
        String fakeTitle = "UnLearningJava";
        Assertions.assertThrows(BookNotFoundException.class, () -> bc.findBook(fakeTitle));
    }
}


