package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.Calculadora;

class CalculadoraTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("BeforeAll");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		System.out.println("AfterAll");
	}

	@BeforeEach
	void setUp() throws Exception {
		System.out.println("BeforeEach");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.println("AfterEach");
	}

	@Test
	void testSumar() {
		int valorEsperado = 3;
		int valorReal = Calculadora.sumar(1, 2);
		assertEquals(valorEsperado, valorReal);
	}
	@Test
	void testRestar() {
	    int valorEsperado = 5;
	    int valorReal = Calculadora.restar(8, 3);
	    assertEquals(valorEsperado, valorReal);
	}

	@Test
	void testMultiplicar() {
	    int valorEsperado = 24;
	    int valorReal = Calculadora.multiplicar(8, 3);
	    assertEquals(valorEsperado, valorReal);
	}

	@Test
	void testDividir() {
	    int valorEsperado = 4;
	    int valorReal = Calculadora.divide(8, 2);
	    assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testDividir0() {
		int valorEsperado = 4;
	    int valorReal = Calculadora.divide(8, 0);
	    assertEquals(valorEsperado, valorReal);
	}
	
}
