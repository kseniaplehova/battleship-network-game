package com.example.battleship.config;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link AppConfig}.
 * Проверяют создание экземпляра, тип объекта и принадлежность к корректному пакету.
 */
public class AppConfigTest {

    /**
     * Проверяет, что экземпляр {@link AppConfig} создаётся без исключений.
     */
    @Test
    public void instantiationSucceeds() {
        AppConfig config = new AppConfig();
        Assert.assertNotNull(config);
    }

    /**
     * Проверяет, что созданный объект является экземпляром класса {@link AppConfig}.
     */
    @Test
    public void isInstanceOfAppConfig() {
        Assert.assertTrue(new AppConfig() instanceof AppConfig);
    }

    /**
     * Проверяет, что класс {@link AppConfig} находится в пакете com.example.battleship.config.
     */
    @Test
    public void appConfigIsInCorrectPackage() {
        Assert.assertEquals(AppConfig.class.getPackageName(), "com.example.battleship.config");
    }
}
