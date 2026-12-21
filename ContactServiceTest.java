import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactServiceTest {

	@Test
	void testAddContact() {
		ContactService service = new ContactService();
		Contact contact = new Contact("12345", "Mack", "Faison", "5551234567", "123 Main St");
		assertDoesNotThrow(() -> service.addContact(contact));
	}

	@Test
	void testAddDuplicateId() {
		ContactService service = new ContactService();
		service.addContact(new Contact("12345", "Mack", "Faison", "5551234567", "123 Main St"));
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(new Contact("12345", "Niko", "Doodle", "5559876543", "456 Oak Ave"));
		});
	}

	@Test
	void testAddNullContact() {
		ContactService service = new ContactService();
		assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
	}

	@Test
	void testDeleteContact() {
		ContactService service = new ContactService();
		service.addContact(new Contact("12345", "Mack", "Faison", "5551234567", "123 Main St"));
		service.deleteContact("12345");
		assertThrows(IllegalArgumentException.class, () -> service.deleteContact("12345"));
	}

	@Test
	void testDeleteMissingContact() {
		ContactService service = new ContactService();
		assertThrows(IllegalArgumentException.class, () -> service.deleteContact("99999"));
	}

	@Test
	void testUpdateContact() {
		ContactService service = new ContactService();
		Contact contact = new Contact("12345", "Mack", "Faison", "5551234567", "123 Main St");
		service.addContact(contact);
		service.updateContact("12345", "Niko", "Doodle", "5559876543", "456 Oak Ave");
		assertEquals("Niko", contact.getFirstName());
		assertEquals("Doodle", contact.getLastName());
		assertEquals("5559876543", contact.getPhone());
		assertEquals("456 Oak Ave", contact.getAddress());
	}

	@Test
	void testUpdateMissingContact() {
		ContactService service = new ContactService();
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateContact("99999", "Niko", "Doodle", "5559876543", "456 Oak Ave");
		});
	}

}
