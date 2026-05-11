package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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
    @Tag("summa")
    void sum1() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(8, 9);
        Assertions.assertEquals(17, summa, "что-то не так");
    }
    @Test
    @DisplayName("Проверка суммирования 2")
    @Tag("summa")
    void sum2() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(20, 9);
        Assertions.assertEquals(29, summa, "что-то не так");
    }

    @Test
    @Tag("summa")
    @DisplayName("Проверка суммирования 3")
    void sum3() {
        Calc calc = new Calc();
        int summa;
        summa = calc.sum(30, 9);
        Assertions.assertEquals(39, summa, "что-то не так");
    }

    @ParameterizedTest(name = "#{index} - сложение {0} и {1} ожидаем {2}")
    @CsvSource({"24, 6, 30", "15, 5, 20"})
    @Tag("summa")
    @DisplayName("Проверка суммирования 4")
    void sum4(int a, int b, int summa) {
        Calc calc = new Calc();
        int summs = calc.sum(a, b);
        Assertions.assertEquals(summa, summs, "что-то не так");
    }

    @Test
    @DisplayName("Проверка вычитания 1")
    @Tag("difference")
    void subtr1() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(8, 9);
        Assertions.assertEquals(-1, difference, "что-то не так");
    }
    @Test
    @DisplayName("Проверка вычитания 2")
    @Tag("difference")
    void subtr2() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(12, 9);
        Assertions.assertEquals(3, difference, "что-то не так");
    }
    @Test
    @DisplayName("Проверка вычитания 3")
    @Tag("difference")
    void subtr3() {
        Calc calc = new Calc();
        int difference;
        difference = calc.subtr(12, 11);
        Assertions.assertEquals(1, difference, "что-то не так");
    }
    @ParameterizedTest(name = "#{index} - вычитаем из {0} число {1} ожидаем {2}")
    @CsvSource({"24, 6, 18", "15, 5, 10"})
    @Tag("difference")
    @DisplayName("Проверка суммирования 4")
    void subtr4(int a, int b, int difference) {
        Calc calc = new Calc();
        int differenc = calc.subtr(a, b);
        Assertions.assertEquals(difference, differenc, "что-то не так");
    }
}