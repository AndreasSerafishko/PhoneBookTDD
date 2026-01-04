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

    @Test
    public void testFindByName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Андрей", "+79001234567");
        String phone = phoneBook.findByName("Андрей");
        assertEquals("+79001234567", phone);
    }

    @Test
    public void testPrintAllNames() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Елена", "+79111111111");
        phoneBook.add("Андрей", "+79001234567");
        phoneBook.add("Дмитрий", "+79222222222");
        String result = phoneBook.printAllNames();
        assertEquals("Андрей, Дмитрий, Елена", result);
    }
}
