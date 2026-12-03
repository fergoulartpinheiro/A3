package Test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void realizarLogin() throws InterruptedException {
        driver.get("https://accounts.spotify.com/login?continue=https%3A%2F%2Fopen.spotify.com%2F");

        // se a sessão não estiver salva, você entra na mão (até 5 minutos)
        new WebDriverWait(driver, Duration.ofMinutes(5))
                .until(ExpectedConditions.urlMatches("^https://open\\.spotify\\.com.*"));

        Assert.assertTrue(driver.getCurrentUrl().contains("open.spotify.com"),
                "O login não levou ao Spotify");

        Thread.sleep(5000);
    }
}