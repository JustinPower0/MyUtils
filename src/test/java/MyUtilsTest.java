/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import com.example.myutils.MyUtils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MyUtilsTest {

    @Test
    void testEsTraspas() {
        assertTrue(MyUtils.esTraspas(2020));
        assertFalse(MyUtils.esTraspas(2019));
        assertTrue(MyUtils.esTraspas(2000));
        assertFalse(MyUtils.esTraspas(1900));

    }

    @Test
    void testEsPrimer() {
        assertTrue(MyUtils.esPrimer(2));
        assertTrue(MyUtils.esPrimer(13));
        assertFalse(MyUtils.esPrimer(15));
        assertFalse(MyUtils.esPrimer(1));
        assertFalse(MyUtils.esPrimer(57));
    }

    @Test
    void testFactorial() {
        assertEquals(1, MyUtils.factorial(0));
        assertEquals(1, MyUtils.factorial(1));
        assertEquals(120, MyUtils.factorial(5));
    }

    @Test
    void testFactorialNegatiu() {
        assertThrows(IllegalArgumentException.class, () -> MyUtils.factorial(-1));
    }

    @Test
    void testInvertirCadena() {
        assertEquals("aloh", MyUtils.invertirCadena("hola"));
        assertEquals("54321", MyUtils.invertirCadena("12345"));
        assertEquals("avaJ", MyUtils.invertirCadena("Java"));
        assertEquals("", MyUtils.invertirCadena(""));
    }

    @Test
    void testExtraerMayor() {
        assertEquals(9, MyUtils.extraerMayor(new int[]{1, 5, 3, 9}));
        assertEquals(7, MyUtils.extraerMayor(new int[]{7, 7, 7}));
        assertEquals(0, MyUtils.extraerMayor(new int[]{0, 0, 0}));
        assertEquals(100, MyUtils.extraerMayor(new int[]{-10, 0, 100, 50}));
    }

    @Test
    void testSumarDigito() {
        assertEquals(6, MyUtils.sumarDigito(123));
        assertEquals(2, MyUtils.sumarDigito(11));
        assertEquals(0, MyUtils.sumarDigito(0));
        assertEquals(30, MyUtils.sumarDigito(9876));
    }


    @Test
    void testProperPrimer() {
        assertEquals(23, MyUtils.properPrimer(20));
        assertEquals(3, MyUtils.properPrimer(2));
        assertEquals(5, MyUtils.properPrimer(3));
        assertEquals(11, MyUtils.properPrimer(10));
        assertEquals(13, MyUtils.properPrimer(11));
        assertEquals(31, MyUtils.properPrimer(29));
        assertEquals(2, MyUtils.properPrimer(0));
        assertEquals(2, MyUtils.properPrimer(-5));
    }

}
