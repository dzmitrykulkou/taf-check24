package de.check24.base;

import de.check24.core.driver.BrowserFactory;
import static de.check24.core.config.ConfigReader.CONFIG;

import de.check24.core.driver.DriverManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

@Slf4j
public abstract class BaseTest {
    @BeforeEach
    public void setup() {
        if (CONFIG.remote()) {
            DriverManager.setDriver(BrowserFactory.createDriver(
                    CONFIG.browser(),
                    CONFIG.headless(),
                    CONFIG.gridUrl()
            ));
        } else {
            DriverManager.setDriver(BrowserFactory.createDriver(
                    CONFIG.browser(),
                    CONFIG.headless()
            ));
        }
        log.info("Starting test on browser: {}\n Headless mode: {}",
                CONFIG.browser(), CONFIG.headless());
    }

    @AfterEach
    public void teardown() {
        DriverManager.closeDriver();
    }
}
