package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import se.yrgo.models.Book;

class BookTest {

	//G
	@Test
	public void test2EqualBooks() {
        Book book1 = new Book(1,"joeys book","joey","213213","branch1",250);
        Book book2 = new Book(1,"joeys book","joey","213213","branch1",250);
        assertEquals(book1, book2);
	}

	//G
	@Test
	public void test2NonEqualBooks() {

        Book book1 = new Book(1,"joeys book","joey","213213","branch1",250);
        Book book2 = new Book(2,"sarahs book","sarah","213214","branch2",150);
        assertNotEquals(book1,book2);
	}

}
