package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UserService Tests")
public class UserServiceSimpleTest {

	UserService service;

	@BeforeAll
	static void initAll() {
		System.out.println("BeforeAll: UserService test suite starting ");
	}

	@AfterAll
	static void tearDownAll() {
		System.out.println("AfterAll: UserService test suite finished ");
	}

	@BeforeEach
	void setUp() {
		service = new UserService();
		System.out.println("BeforeEach: setup complete ");
	}

	@AfterEach
	void tearDown() {
		System.out.println("AfterEach: cleanup done ");
	}

	@Test
	@DisplayName("Valid email should return true")
	void testValidEmail() {
		assertTrue(service.isValidEmail("user@example.com"));
		assertTrue(service.isValidEmail("test@test.org"));
	}

	@Test
	@DisplayName("Invalid email should return false")
	void testInvalidEmail() {
		assertFalse(service.isValidEmail("notanemail"));
		assertFalse(service.isValidEmail(null));
	}

	@Test
	@DisplayName("Valid credentials should authenticate")
	void testAuthenticateValid() {
		assertTrue(service.authenticate("admin", "1234"));
	}

	@Test
	@DisplayName("Wrong credentials should not authenticate")
	void testAuthenticateInvalid() {
		assertFalse(service.authenticate("admin", "wrongpass"));
		assertFalse(service.authenticate("unknown", "1234"));
	}

	@ParameterizedTest
	@DisplayName("Parameterized: email validation")
	@CsvSource({
			"user@example.com, true",
			"noatsign.com, false",
			"missing@dot, false",
			"valid@mail.org, true"
	})
	void testEmailParameterized(String email, boolean expected) {
		assertEquals(expected, service.isValidEmail(email));
	}

	@Test
	@DisplayName("Authentication completes within time limit")
	@Timeout(1)
	void testAuthenticateTimeout() {
		assertTrue(service.authenticate("admin", "1234"));
	}

	@Test
	@Disabled("Intentionally failing: fix by changing expected to false")
	@DisplayName("DISABLED: Wrong authentication result on purpose")
	void testWrongAuthentication() {
		assertTrue(service.authenticate("hacker", "0000"));
	}
}