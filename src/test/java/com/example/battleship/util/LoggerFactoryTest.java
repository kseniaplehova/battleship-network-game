package com.example.battleship.util;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.logging.Logger;

/**
 * Unit-тесты для класса {@link LoggerFactory}.
 * Проверяют создание логгеров, корректность их имён и структуру вспомогательного класса.
 */
public class LoggerFactoryTest {

    /**
     * Проверяет, что метод getLogger возвращает не-null экземпляр {@link Logger}.
     */
    @Test
    public void getLoggerReturnsNonNull() {
        Logger logger = LoggerFactory.getLogger(LoggerFactoryTest.class);
        Assert.assertNotNull(logger);
    }

    /**
     * Проверяет, что имя возвращённого логгера совпадает с полным именем переданного класса.
     */
    @Test
    public void getLoggerReturnsCorrectName() {
        Logger logger = LoggerFactory.getLogger(LoggerFactoryTest.class);
        Assert.assertEquals(logger.getName(), LoggerFactoryTest.class.getName());
    }

    /**
     * Проверяет, что два вызова getLogger для одного класса возвращают логгеры с одинаковым именем.
     */
    @Test
    public void getLoggerCalledTwiceReturnsSameName() {
        Logger first = LoggerFactory.getLogger(LoggerFactoryTest.class);
        Logger second = LoggerFactory.getLogger(LoggerFactoryTest.class);
        Assert.assertEquals(first.getName(), second.getName());
    }

    /**
     * Проверяет, что для другого класса getLogger возвращает логгер с именем этого класса.
     */
    @Test
    public void getLoggerForDifferentClassReturnsDifferentName() {
        Logger logger = LoggerFactory.getLogger(String.class);
        Assert.assertEquals(logger.getName(), String.class.getName());
    }

    /**
     * Проверяет, что класс {@link LoggerFactory} объявлен как final.
     */
    @Test
    public void loggerFactoryClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(LoggerFactory.class.getModifiers()));
    }
}
