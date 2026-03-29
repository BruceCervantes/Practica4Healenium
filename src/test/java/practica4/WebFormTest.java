package practica4;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebFormTest {

    @Test
    public void llenarFormulario() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        // Campo de texto — el profe usa By.id cuando el elemento tiene id
        WebElement texto = driver.findElement(By.id("my-text-id"));
        texto.sendKeys("Bruce Practica4");

        // Password — este campo no tiene id, se localiza por name
        WebElement password = driver.findElement(By.name("my-password"));
        password.sendKeys("Passw0rd!");

        // Textarea — se localiza con cssSelector igual que en el ejemplo del profe
        WebElement textarea = driver.findElement(By.cssSelector("textarea[class=form-control][name=my-textarea]"));
        textarea.sendKeys("Prueba de automatizacion con Selenium WebDriver");

        // Dropdown — se usa la clase Select de Selenium para manejar <select>
        WebElement dropdownElement = driver.findElement(By.name("my-select"));
        Select select = new Select(dropdownElement);
        select.selectByVisibleText("Two");

        // Checkboxes — se revisa el estado antes de hacer click para no desmarcarlos
        WebElement check1 = driver.findElement(By.id("my-check-1"));
        if (check1.isSelected()) {
            check1.click();
        }
        WebElement check2 = driver.findElement(By.id("my-check-2"));
        if (!check2.isSelected()) {
            check2.click();
        }

        // Radio button
        WebElement radio = driver.findElement(By.id("my-radio-2"));
        radio.click();

        // Date picker — se manda como texto en formato yyyy-MM-dd
        WebElement fecha = driver.findElement(By.name("my-date"));
        fecha.sendKeys("2026-03-28");

        // Botón de envío
        WebElement submit = driver.findElement(By.cssSelector("button[type=submit]"));
        submit.click();

        // Verificar que el formulario se envió correctamente
        WebElement confirmacion = driver.findElement(By.cssSelector("h1[class=display-6]"));
        if (confirmacion.getText().equals("Form submitted")) {
            System.out.println("Formulario enviado correctamente - Parte 1 OK");
        }

        driver.quit();
    }
}
