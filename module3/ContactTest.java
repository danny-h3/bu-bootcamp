import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactTest {
    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Mr. Crabs", "+1 617 555 0103");
    }

    @Test
    void constructor_setsNameCorrectly() {
        assertEquals("Mr. Crabs", contact.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly() {
        assertEquals("+1 617 555 0103", contact.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed() {
        Contact spongeBob = new Contact("Sponge Bob", "+1 617 555 0102");
        assertEquals("Sponge Bob", spongeBob.getName());
    }

    @Test
    void toString_containsName() {
        assertTrue(contact.toString().contains("Mr. Crabs"));
    }

    @Test
    void toString_containsPhone() {
        assertTrue(contact.toString().contains("+1 617 555 0103"));
    }

    @Test
    void getPhone_returnsSeparateNumbers_whenContactsHaveSameName() {
        Contact otherContact = new Contact("Mr. Crabs", "+1 617 555 0199");

        assertEquals("+1 617 555 0103", contact.getPhone());
        assertEquals("+1 617 555 0199", otherContact.getPhone());
    }
}
