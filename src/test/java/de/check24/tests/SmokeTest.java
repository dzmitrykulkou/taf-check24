package de.check24.tests;

import de.check24.base.BaseTest;
import de.check24.steps.HomeSteps;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SmokeTest extends BaseTest {

    @Test
    void testHomePage() {
        String url = new HomeSteps().openHomePageAndDismissCookie().getCurrentUrl();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertThat(url).isEqualTo("https://www.check24.de/");
    }

    @Test
    void testHomePage1() {
        String url = new HomeSteps().openHomePageAndDismissCookie().getCurrentUrl();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        assertThat(url).isEqualTo("https://www.check24.de/");
    }

    @Test
    void testHomePage2() {
        String url = new HomeSteps().openHomePageAndDismissCookie().getCurrentUrl();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertThat(url).isEqualTo("https://www.check24.de/");
    }

    @Test
    void testHomePage3() {
        String url = new HomeSteps().openHomePageAndDismissCookie().getCurrentUrl();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertThat(url).isEqualTo("https://www.check24.de/");
    }
}
