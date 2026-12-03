package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CriarPlaylistTest extends BaseTest {

    @Test
    public void criarPlaylist() throws InterruptedException {
        driver.get("https://open.spotify.com/");

        espera.until(ExpectedConditions.elementToBeClickable(By.cssSelector(
                "[data-testid='create-playlist-button'], button[aria-label*='Criar'], button[aria-label*='Create']"
        ))).click();

        espera.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//*[@role='menuitem' and contains(translate(., 'P', 'p'), 'playlist')]"
        ))).click();

        espera.until(ExpectedConditions.urlContains("/playlist/"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/playlist/"),
                "A playlist não foi criada");

        // guarda o endereço para os próximos testes
        urlPlaylist = driver.getCurrentUrl();

        Thread.sleep(5000);
    }
}