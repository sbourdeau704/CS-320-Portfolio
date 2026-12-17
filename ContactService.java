package contactservice;
import java.util.HashMap;
import java.util.Map;
public class ContactService {
	private final Map<String, Contact> contacts = new HashMap<>();
	public void addContact(Contact contact) {
		if (contact == null) {
		    throw new IllegalArgumentException("Contact cannot be null");
		}
		if (contacts.containsKey(contact.getContactID())) {
		    throw new IllegalArgumentException("Contact ID already exists");
		}
		contacts.put(contact.getContactID(), contact);
	}
	public void deleteContact(String contactID) {
		if (contacts.remove(contactID) == null) {
		    throw new IllegalArgumentException("Contact ID not found");
		}
	}
	public void updateContact(String contactID, String firstName,
            String lastName, String phone, String address) {
		Contact contact = contacts.get(contactID);
		
		if (contact == null) {
		    throw new IllegalArgumentException("Contact ID not found");
		}
		contact.setFirstName(firstName);
		
		contact.setLastName(lastName);
		
		contact.setPhone(phone);
		
		contact.setAddress(address);
}
}
