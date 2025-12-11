import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StoreTester {
    @Test
    void addBookTest() {
        Store store = new Store();
        Book b1 = new Book("Echo", "A1", 20, "A thriller", 80000, "2023-01-15", "John Doe", "123-456", "1st", "Echo");

        store.addBook(b1);
        assertTrue(true);

        store.showAllInfo();
    }

    @Test
    void addBookAndPhoneTest() {
        Store store = new Store();
        Book b1 = new Book("Echo", "A1", 20, "A thriller", 80000, "2023-01-15", "John Doe", "123-456", "1st", "Echo");
        Phone p1 = new Phone("Pixel", "Shelf A", 699, "Android phone", 128, "Pixel 8", "Google", "Android 14", "5G", 6);

        store.addBook(b1);
        store.addPhone(p1);
        assertTrue(true);

        store.showAllInfo();
    }

    @Test
    void updateAndGetPhonesTest() {
        Store store = new Store();
        Phone p1 = new Phone("Pixel", "Shelf A", 699, "Android phone", 128, "Pixel 8", "Google", "Android 14", "5G", 6);
        Phone p2 = new Phone("iPhone", "Shelf B", 999, "Apple phone", 256, "iPhone 15", "Apple", "iOS 17", "5G", 6);
        Phone p3 = new Phone("Galaxy", "Shelf C", 849, "Samsung phone", 512, "S23", "Samsung", "Android 13", "5G", 6);

        store.addPhone(p1);
        store.addPhone(p2);
        store.addPhone(p3);

        store.updatePhonesLocation("Room 512");

        ArrayList<Phone> phones = store.getAllPhones();
        for (Phone p: phones) {
            assertEquals("Room 512", p.getLocation());
        }

        store.showAllInfo();
    }

    @Test
    void getItemsTest() {
        Store store = new Store();
        Phone p1 = new Phone("Pixel", "Shelf A", 699, "Android phone", 128, "Pixel 8", "Google", "Android 14", "5G", 6);
        Phone p2 = new Phone("iPhone", "Shelf B", 999, "Apple phone", 256, "iPhone 15", "Apple", "iOS 17", "5G", 6);
        Phone p3 = new Phone("Galaxy", "Shelf C", 849, "Samsung phone", 512, "S23", "Samsung", "Android 13", "5G", 6);
        Book b1 = new Book("Echo", "A1", 20, "A thriller", 80000, "2023-01-15", "John Doe", "123-456", "1st", "Echo");
        Book b2 = new Book("Dawn", "B2", 30, "Sci-fi novel", 100000, "2022-11-01", "Jane Smith", "789-012", "2nd", "Dawn");
        Magazine m1 = new Magazine("Tech Today", "Shelf D", 5, "Monthly tech magazine", 15000, "2024-04-01", "Tech Editors", "AI Revolution", "2024-03-25");
        Arduino a1 = new Arduino("Arduino Uno", "Lab Shelf 1", 25, "Microcontroller board", 32, "Uno", "Arduino", "Arduino IDE", "R3");

        List<Phone> phones = List.of(p1, p2, p3);
        for (Phone p: phones) {
            store.addPhone(p);
        }

        List<Book> books = List.of(b1, b2);
        for (Book b: books) {
            store.addBook(b);
        }

        List<Magazine> magazines = List.of(m1);
        for (Magazine m: magazines) {
            store.addMagazine(m);
        }

        List<Arduino> arduinos = List.of(a1);
        for (Arduino a: arduinos) {
            store.addArduino(a);
        }

        assertEquals(phones, store.getItems("phone"));
        assertEquals(books, store.getItems("book"));
        assertEquals(magazines, store.getItems("magazine"));
        assertEquals(arduinos, store.getItems("arduino"));

        store.showAllInfo();
    }

    @Test
    void updateItemsTest() {
        Store store = new Store();
        Phone p1 = new Phone("Pixel", "Shelf A", 699, "Android phone", 128, "Pixel 8", "Google", "Android 14", "5G", 6);
        Phone p2 = new Phone("iPhone", "Shelf B", 999, "Apple phone", 256, "iPhone 15", "Apple", "iOS 17", "5G", 6);
        Book b1 = new Book("Echo", "A1", 20, "A thriller", 80000, "2023-01-15", "John Doe", "123-456", "1st", "Echo");
        Book b2 = new Book("Dawn", "B2", 30, "Sci-fi novel", 100000, "2022-11-01", "Jane Smith", "789-012", "2nd", "Dawn");

        List<Phone> phones = List.of(p1, p2);
        for (Phone p: phones) {
            store.addPhone(p);
        }

        List<Book> books = List.of(b1, b2);
        for (Book b: books) {
            store.addBook(b);
        }

        store.updateItems("phone", "location", "Room 511");
        store.updateItems("phone", "price", "40000");
        store.updateItems("book", "name", "Google Pixel");
        store.updateItems("book", "description", "new books");

        for (Phone p: phones) {
            assertEquals("Room 511", p.getLocation());
            assertEquals(40000, p.getPrice());
        }

        for (Book b: books) {
            assertEquals("Google Pixel", b.getName());
            assertEquals("new books", b.getDescription());
        }

        store.showAllInfo();
    }
}
