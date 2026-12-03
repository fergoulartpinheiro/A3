package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

public class BaseTest {

    protected static final String NOME_PLAYLIST = "Minha playlist";

    protected static WebDriver driver;
    protected static WebDriverWait espera;
    protected static String urlPlaylist;

    @BeforeSuite(alwaysRun = true)
    public void abrirChrome() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--user-data-dir=C:\\ChromeTestesSpotify");
        driver = new ChromeDriver(options);
        espera = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @AfterSuite(alwaysRun = true)
    public void fecharChrome() {
        if (driver != null) driver.quit();
    }

    protected void abrirPlaylist() {
        Assert.assertNotNull(urlPlaylist, "A playlist ainda não foi criada (UC02)");
        driver.get(urlPlaylist);
        espera.until(ExpectedConditions.urlContains("/playlist/"));
    }
}