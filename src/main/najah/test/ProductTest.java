package main.najah.test;

import main.najah.code.Product;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Tests")
public class ProductTest {

	Product p;

	@BeforeAll
	static void initAll() {
		System.out.println("BeforeAll: Product test suite starting");
	}

	@AfterAll
	static void tearDownAll() {
		System.out.println("AfterAll: Product test suite finished ");
	}

	@BeforeEach
	void setUp() {
		p = new Product("Apple", 100.0);
		System.out.println("BeforeEach: setup complete ");
	}

	@AfterEach
	void tearDown() {
		System.out.println("AfterEach: cleanup done ");
	}

	@Test
	@DisplayName("Valid product creation")
	void testValidProduct() {
		assertEquals("Apple", p.getName());
		assertEquals(100.0, p.getPrice());
	}

	@Test
	@DisplayName("Negative price should throw exception")
	void testNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> new Product("Bad", -10));
	}

	@Test
	@DisplayName("Apply valid discount")
	void testValidDiscount() {
		p.applyDiscount(10);
		assertEquals(90.0, p.getFinalPrice());
		assertEquals(10.0, p.getDiscount());
	}

	@Test
	@DisplayName("Invalid discount should throw exception")
	void testInvalidDiscount() {
		assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(60));
		assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-5));
	}

	@ParameterizedTest
	@DisplayName("Parameterized: final price after discount")
	@CsvSource({"10, 90.0", "20, 80.0", "50, 50.0"})
	void testFinalPriceParameterized(double discount, double expected) {
		p.applyDiscount(discount);
		assertEquals(expected, p.getFinalPrice());
	}

	@Test
	@DisplayName("Product operation completes within time limit")
	@Timeout(1)
	void testProductTimeout() {
		p.applyDiscount(25);
		assertEquals(75.0, p.getFinalPrice());
	}

	@Test
	@Disabled("Intentionally failing: fix by changing expected value from 999 to 90.0")
	@DisplayName("DISABLED: Wrong final price on purpose")
	void testWrongFinalPrice() {
		p.applyDiscount(10);
		assertEquals(999, p.getFinalPrice());
	}
}