package net.javaguides;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator operations test")
class CalculatorTest {

    private static Calculator calculator;

    @BeforeAll//Se ejecuta solo una vex antes de que todas las pruebas se ejecuten
    static void setUpBeforeClass(){
        calculator = new Calculator();
        System.out.println("SetUpBeforeClass method is calling...");
    }

    @AfterAll//Se ejecuta despues de que todos los test se ejecuten
    static void tearDownAfterClass(){
        calculator = null;
        System.out.println("tearDownAfterClass method calling...");
    }

//    @BeforeEach //Este codigo se ejecutara antes de cada test
//    void setUp(){
//        calculator = new Calculator();
//        System.out.println("SetUp method calling...");
//    }

//    @AfterEach //Este se ejecutara despues de cada test
//    void tearDown(){
//        calculator = null;
//        System.out.println("tearDown method calling...");
//    }

    @DisplayName("Test addition of two numbers")
    @Test
    public void addTest(){
        int actualResult = calculator.add(10,20);

        assertEquals(30,actualResult);
        System.out.println("addTest method calling...");
    }

    @DisplayName("Test substraction of two numbers")
    @Test
    public void subtractTest(){
        int actualResult = calculator.subtract(20,10);

        assertEquals(10,actualResult);
        System.out.println("subtractTest method calling...");
    }

    @Disabled("Disable until bug #40 is fixed") //Desactiva esta prueba para que no se ejecute
    @DisplayName("Test multiply of two numbers")
    @Test
    public void multiplyTest(){
        int actualResult = calculator.multiply(2,10);

        assertEquals(20,actualResult);
        System.out.println("multiplyTest method calling...");
    }

    @DisplayName("Test divide of two numbers")
    @Test
    public void divideTest(){
        int actualResult = calculator.divide(10,2);

        assertEquals(5,actualResult);
        System.out.println("divideTest method calling...");
    }

}