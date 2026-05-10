package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {

    @BeforeAll
    public static void start(){
        System.out.println("Начинаем наше тестирование");
    }

    @BeforeEach
    public void cul(){
        System.out.println("Ну ка что тут");
    }
    @AfterAll
    public static void end() {
        System.out.println("Все круто, всем пока");
    }

    @AfterEach
    public void cull(){
        System.out.println("красавчик, все получилось");
    }
    @Test
    @DisplayName("Проверка суммирования 1")
    void sum1() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(8, 9);
        Assertions.assertEquals(17, summa, "что-то не так");
    }
    @Test
    @DisplayName("Проверка суммирования 2")
    void sum2() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(20, 9);
        Assertions.assertEquals(29, summa, "что-то не так");
    }

    @Test
    @DisplayName("Проверка суммирования 3")
    void sum3() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(30, 9);
        Assertions.assertEquals(39, summa, "что-то не так");
    }

    @Test
    @DisplayName("Проверка вычитания 1")
    void subtr1() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(8, 9);
        Assertions.assertEquals(-1, difference, "что-то не так");
    }
    @Test
    @DisplayName("Проверка вычитания 2")
    void subtr2() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(12, 9);
        Assertions.assertEquals(3, difference, "что-то не так");
    }
    @Test
    @DisplayName("Проверка вычитания 3")
    void subtr3() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(12, 11);
        Assertions.assertEquals(1, difference, "что-то не так");
    }
}