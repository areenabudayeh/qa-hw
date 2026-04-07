package main.najah.test;

import main.najah.code.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Execution(ExecutionMode.CONCURRENT)
public class CalculatorTest {

	Calculator calc;

	@BeforeAll
	static void initAll() {
		System.out.println("BeforeAll: Calculator test suite starting ");
	}

	@AfterAll
	static void tearDownAll() {
		System.out.println("AfterAll: Calculator test suite finished ");
	}

	@BeforeEach
	void setUp() {
		calc = new Calculator();
		System.out.println("BeforeEach: setup complete ");
	}

	@AfterEach
	void tearDown() {
		System.out.println("AfterEach: cleanup done ");
	}

	@Test
	@Order(1)
	@DisplayName("Add multiple numbers - valid input")
	void testAddValid() {
		assertEquals(10, calc.add(1, 2, 3, 4));
		assertEquals(0, calc.add());
	}


	@Test
	@Order(2)
	@DisplayName("Divide two numbers - valid input")
	void testDivideValid() {
		assertEquals(5, calc.divide(10, 2));
		assertEquals(3, calc.divide(9, 3));
	}

	@Test
	@Order(3)
	@DisplayName("Divide by zero - should throw exception")
	void testDivideByZero() {
		assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
	}

	@Test
	@Order(4)
	@DisplayName("Factorial of valid numbers")
	void testFactorialValid() {
		assertEquals(1, calc.factorial(0));
		assertEquals(120, calc.factorial(5));
	}

	@Test
	@Order(5)
	@DisplayName("Factorial of negative number - should throw exception")
	void testFactorialNegative() {
		assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
	}

	@ParameterizedTest
	@Order(6)
	@DisplayName("Parameterized: factorial of multiple values")
	@CsvSource({"0, 1", "1, 1", "3, 6", "5, 120"})
	void testFactorialParameterized(int input, int expected) {
		assertEquals(expected, calc.factorial(input));
	}

	@Test
	@Order(7)
	@DisplayName("Factorial completes within time limit")
	@Timeout(1)
	void testFactorialTimeout() {
		assertEquals(5040, calc.factorial(7));
	}

	@Test
	@Order(8)
	@Disabled("Intentionally failing: fix by changing expected value from 99 to 10")
	@DisplayName("DISABLED: Wrong expected value on purpose")
	void testAddWrongExpected() {
		assertEquals(99, calc.add(1, 2, 3, 4));
	}
}