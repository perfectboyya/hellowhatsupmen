package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {

    @Test
    void sum1() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(8, 9);
        Assertions.assertEquals(17, summa, "что-то не так");
    }
    @Test
    void sum2() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(20, 9);
        Assertions.assertEquals(29, summa, "что-то не так");
    }

    @Test
    void sum3() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(30, 9);
        Assertions.assertEquals(39, summa, "что-то не так");
    }

    @Test
    void subtr1() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(8, 9);
        Assertions.assertEquals(-1, difference, "что-то не так");
    }
    @Test
    void subtr2() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(12, 9);
        Assertions.assertEquals(3, difference, "что-то не так");
    }
    @Test
    void subtr3() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(12, 11);
        Assertions.assertEquals(1, difference, "что-то не так");
    }
}