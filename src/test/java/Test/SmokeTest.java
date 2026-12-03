package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest {

    @Test
    public void abreSpotify() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://open.spotify.com/");
            Assert.assertTrue(driver.getTitle().contains("Spotify"));
        } finally {
            driver.quit();
        }
    }
}