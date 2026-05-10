package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {

    @Test
    void sum() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(8, 9);
        Assertions.assertEquals(17, summa, "что-то не так");
    }

    @Test
    void subtr() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(8, 9);
        Assertions.assertEquals(-1, difference, "что-то не так");
    }
}