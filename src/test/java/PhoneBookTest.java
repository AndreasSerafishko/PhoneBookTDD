import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    @Test
    public void testAddFirstContact() {
        PhoneBook phoneBook = new PhoneBook();
        int count = phoneBook.add("Андрей", "+79001234567");
        assertEquals(1, count);
    }

    @Test
    public void testFindByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Андрей", "+79001234567");
        String name = phoneBook.findByNumber("+79001234567");
        assertEquals("Андрей", name);
    }
}
