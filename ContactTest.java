package contactservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class ContactTest {
@Test
void testContactCreation() {
	Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");
	
	assertEquals("12345", contact.getContactID());
	assertEquals("John", contact.getFirstName());
	assertEquals("Smith", contact.getLastName());
	assertEquals("1234567890", contact.getPhone());
	assertEquals("123 Main St", contact.getAddress());
}
@Test
void testInvalidContactID() {
	assertThrows(IllegalArgumentException.class, () -> {
	    new Contact("12345678901", "John", "Smith",
	                "1234567890", "123 Main St");
	});
}
@Test
void testInvalidFirstName() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Contact("12345", "Christopher", "Smith",
                    "1234567890", "123 Main St");
    });
}
@Test
void testInvalidPhone() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Contact("12345", "John", "Smith",
                    "12345", "123 Main St");
    });
}
@Test
void testInvalidAddress() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Contact("12345", "John", "Smith",
                    "1234567890",
                    "1234567890123456789012345678901");
    });
}
@Test
void testUpdateFirstName() {
    Contact contact = new Contact("12345", "John", "Smith",
            "1234567890", "123 Main St");

    contact.setFirstName("Jane");

    assertEquals("Jane", contact.getFirstName());
}
}
