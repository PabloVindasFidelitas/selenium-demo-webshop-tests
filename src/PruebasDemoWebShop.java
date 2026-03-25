import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class PruebasDemoWebShop {

    public static void main(String[] args) {

        // Se crea el driver que controla el navegador Chrome
        WebDriver driver = new ChromeDriver();

        // Se maximiza la ventana para mejor visualización
        driver.manage().window().maximize();

        // Se define un tiempo de espera explícito de hasta 10 segundos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            // Caso 1: Acceso al sistema
            // Se abre la página principal y se valida que el título sea correcto
            driver.get("https://demowebshop.tricentis.com/");
            if (driver.getTitle().contains("Demo Web Shop")) {
                System.out.println("Caso 1 OK");
            }

            // Caso 2: Búsqueda de producto
            // Se ingresa el texto "laptop" en el buscador y se ejecuta la búsqueda
            driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
            driver.findElement(By.cssSelector("input[value='Search']")).click();
            System.out.println("Caso 2 OK");

            // Caso 3: Selección de producto
            // Se espera que el producto esté disponible y luego se selecciona
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("14.1-inch Laptop"))).click();
            System.out.println("Caso 3 OK");

            // Caso 4: Agregar producto al carrito
            // Se espera a que el botón esté presente y clickable, luego se agrega al carrito
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.id("add-to-cart-button-31")));

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("add-to-cart-button-31"))).click();

            System.out.println("Caso 4 OK");

            // Caso 5: Acceso al carrito de compras
            // Se navega al carrito para visualizar los productos agregados
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Shopping cart"))).click();
            System.out.println("Caso 5 OK");

            // Caso 6: Validación del producto en el carrito
            // Se verifica que el producto agregado se encuentre en el carrito
            if (driver.getPageSource().contains("14.1-inch Laptop")) {
                System.out.println("Caso 6 OK");
            }

        } catch (Exception e) {
            // En caso de error, se imprime la excepción
            e.printStackTrace();
        } finally {
            // Se cierra el navegador al finalizar la ejecución
            driver.quit();
        }
    }
}