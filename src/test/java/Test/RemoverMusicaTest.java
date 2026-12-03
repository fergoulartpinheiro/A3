package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class RemoverMusicaTest extends BaseTest {

    @Test
    public void removerMusica() throws InterruptedException {
        abrirPlaylist();

        WebElement musica = espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='tracklist-row']")));

        Thread.sleep(2000);

        new Actions(driver).moveToElement(musica).perform();

        musica.findElement(By.cssSelector(
                "[data-testid='more-button'], button[aria-label*='Mais'], button[aria-label*='More']"
        )).click();

        espera.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//*[@role='menuitem' and (contains(., 'Remover desta playlist') or contains(., 'Remove from this playlist'))]"
        ))).click();

        // confirma que ESTA música saiu da página (mesmo que apareçam sugestões)
        espera.until(ExpectedConditions.stalenessOf(musica));

        Thread.sleep(3000);
    }
}