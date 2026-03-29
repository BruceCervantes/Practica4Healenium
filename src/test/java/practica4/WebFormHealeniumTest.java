package practica4;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebFormHealeniumTest {

    // IMPORTANTE: antes de correr este test hay que tener Docker encendido
    // y los servicios de Healenium corriendo con:
    //   docker-compose up -d   (desde la carpeta healenium/)

    @Test
    public void llenarFormularioConHealenium() throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        // La única diferencia con la Parte 1: se envuelve el ChromeDriver
        // con SelfHealingDriver para activar el self-healing
        WebDriver delegate = new ChromeDriver();
        SelfHealingDriver driver = SelfHealingDriver.create(delegate);

        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        WebElement texto = driver.findElement(By.id("my-text-id"));
        texto.sendKeys("Bruce Practica4");

        WebElement password = driver.findElement(By.name("my-password"));
        password.sendKeys("Passw0rd!");

        WebElement textarea = driver.findElement(By.cssSelector("textarea[class=form-control][name=my-textarea]"));
        textarea.sendKeys("Prueba de automatizacion con Healenium activo");

        WebElement dropdownElement = driver.findElement(By.name("my-select"));
        Select select = new Select(dropdownElement);
        select.selectByVisibleText("Two");

        WebElement check1 = driver.findElement(By.id("my-check-1"));
        if (check1.isSelected()) {
            check1.click();
        }
        WebElement check2 = driver.findElement(By.id("my-check-2"));
        if (!check2.isSelected()) {
            check2.click();
        }

        WebElement radio = driver.findElement(By.id("my-radio-2"));
        radio.click();

        WebElement fecha = driver.findElement(By.name("my-date"));
        fecha.sendKeys("2026-03-28");

        WebElement submit = driver.findElement(By.cssSelector("button[type=submit]"));
        submit.click();

        WebElement confirmacion = driver.findElement(By.cssSelector("h1[class=display-6]"));
        if (confirmacion.getText().equals("Form submitted")) {
            System.out.println("Formulario enviado correctamente - Parte 2 OK");
        }

        driver.quit();
    }
}
