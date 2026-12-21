import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

	@Test
	void testValidContact() {
		Contact contact = new Contact("12345", "Mack", "Faison", "5551234567", "123 Main St");
		assertEquals("12345", contact.getContactId());
		assertEquals("Mack", contact.getFirstName());
		assertEquals("Faison", contact.getLastName());
		assertEquals("5551234567", contact.getPhone());
		assertEquals("123 Main St", contact.getAddress());
	}

	@Test
	void testContactIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "Mack", "Faison", "5551234567", "123 Main St");
		});
	}

	@Test
	void testContactIdNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "Mack", "Faison", "5551234567", "123 Main St");
		});
	}

	@Test
	void testInvalidFirstName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", null, "Faison", "5551234567", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mackenzie12", "Faison", "5551234567", "123 Main St");
		});
	}

	@Test
	void testInvalidLastName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", null, "5551234567", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faisonsmith", "5551234567", "123 Main St");
		});
	}

	@Test
	void testInvalidPhone() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faison", null, "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faison", "555123456", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faison", "555123456a", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faison", "55512345678", "123 Main St");
		});
	}

	@Test
	void testInvalidAddress() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faison", "5551234567", null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Mack", "Faison", "5551234567", "1234567890123456789012345678901");
		});
	}

}
