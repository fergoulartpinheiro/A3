package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class PausarMusicaTest extends BaseTest {

    @Test
    public void pausarMusica() throws InterruptedException {
        espera.until(ExpectedConditions.elementToBeClickable(By.cssSelector(
                "[data-testid='control-button-pause'], button[aria-label='Pausar'], button[aria-label='Pause']"
        ))).click();

        // depois de pausar, o botão volta a ser "tocar"
        espera.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(
                "[data-testid='control-button-play'], button[aria-label='Tocar'], button[aria-label='Play']"
        )));

        Thread.sleep(3000);
    }
}