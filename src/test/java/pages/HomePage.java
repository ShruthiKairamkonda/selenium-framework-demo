package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class HomePage {
  private final WebDriver driver; private final WebDriverWait wait;
  private final By heading = By.tagName("h1");
  public HomePage(WebDriver driver) { this.driver = driver; this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); }
  public void open(String url) { driver.get(url); }
  public boolean headingVisible() { return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).isDisplayed(); }
}
