package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class ReproduzirMusicaTest extends BaseTest {

    @Test
    public void reproduzirMusica() throws InterruptedException {
        // 1) abre a playlist e espera a música aparecer
        abrirPlaylist();

        WebElement musica = espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='tracklist-row']")));

        // 2) pausa para mostrar a música dentro da playlist
        Thread.sleep(2000);

        // 3) dá play
        new Actions(driver).moveToElement(musica).perform();
        musica.findElement(By.cssSelector(
                "[data-testid='play-button'], button[aria-label*='Tocar'], button[aria-label*='Play']"
        )).click();

        // confirma que está tocando (o botão vira "pausar")
        espera.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(
                "[data-testid='control-button-pause'], button[aria-label='Pausar'], button[aria-label='Pause']"
        )));

        // 4) toca por 6 segundos
        Thread.sleep(6000);
    }
}