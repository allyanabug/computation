package devops_lab.Computation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class CalculatorTest {
	private Calculator calculator;
	private static int count = 0;
	
	@BeforeAll
	static void beforeALL() {
		System.out.printf("[Before All] Calculator Test Suite starting ... by allyana\n\n");
	}
	
	@BeforeEach
	void beforeEachTest(TestInfo testInfo) {
		calculator = new Calculator();
		System.out.printf("[Before Each] Starting Test #%d: %s\n", ++count, testInfo.getDisplayName());
	}

	@ParameterizedTest(name = "{0} + {1} = {2}")
	@DisplayName("Add two numbers")
	@MethodSource("provideAddData")
	public void add_twoNumbers(int input1, int input2, int expected) {
		
		int result = calculator.add(input1, input2);
		
		assertEquals(expected, result);
	}
	
	static Stream<Arguments> provideAddData() {
		
		return Stream.of(
				Arguments.of(100, 2, 102),
				Arguments.of(100, -2, 98),
				Arguments.of(-100, 2, -98),
				Arguments.of(-100, -2, -102)
				);
		
	}
	
	@ParameterizedTest(name = "{0} - {1} = {2}")
	@DisplayName("Subtract two numbers")
	@CsvSource({
		"100, 2, 98",
		"100, -2, 102",
		"-100, 2, -102",
		"-100, -2, -98"
	})
	public void substract_twoNumbers(int input1, int input2, int expected) {
		
		int result = calculator.subtract(input1, input2);
		assertEquals(expected, result);
	}
	
	@ParameterizedTest(name = "{0} * {1} = {2}")
	@DisplayName("Multiply two numbers")
	@CsvFileSource(resources = "/data/multiplication_data.csv", numLinesToSkip = 0)
	public void multiple_twoNumbers(int input1, int input2, int expected) {
		
		int result = calculator.multiple(input1, input2);
		assertEquals(expected, result);
	}
	
	@Test
	public void divide_byZero() {		
			assertThrows(IllegalArgumentException.class, () -> calculator.divide(10,0));
	}
	
	@Test
    void testDivide_NegativeCase_ByZero() {
        Calculator calc = new Calculator();
        
        // Assertions.assertThrows is MANDATORY for testing exception handling.
        // It passes if the code block inside the lambda function THROWS the specified exception.
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calc.divide(10, 0); 
        }, "Should throw IllegalArgumentException when dividing by zero.");
    }
	
	@AfterEach
	void afterEachTest(TestInfo testInfo) {
		System.out.printf("[After Each] Finish Test #%d: %s\n\n", count, testInfo.getDisplayName());
	}
	
	@AfterAll
	static void afterall() {
		System.out.printf("\n[After All] completed %d test invocations allyana.\n", count);
	}

}
