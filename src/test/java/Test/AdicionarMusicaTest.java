package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class AdicionarMusicaTest extends BaseTest {

    @Test
    public void adicionarMusica() throws InterruptedException {
        driver.get("https://open.spotify.com/search/Revela%C3%A7%C3%A3o/tracks");

        WebElement primeiraMusica = espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='tracklist-row']")));

        new Actions(driver).moveToElement(primeiraMusica).perform();

        primeiraMusica.findElement(By.cssSelector(
                "[data-testid='more-button'], button[aria-label*='Mais'], button[aria-label*='More']"
        )).click();

        espera.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//*[@role='menuitem' and (contains(., 'Adicionar') or contains(., 'Add'))]"
        ))).click();

        espera.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//*[(@role='menuitem' or @role='option' or @role='button') and contains(., '" + NOME_PLAYLIST + "')]"
        ))).click();

        Thread.sleep(5000);
    }
}