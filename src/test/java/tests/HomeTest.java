package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.HomePage;
public class HomeTest {
  private WebDriver driver;
  @BeforeMethod public void setUp() {
    ChromeOptions o = new ChromeOptions(); o.addArguments("--headless=new");
    driver = new ChromeDriver(o);
  }
  @Test public void homePageLoads() {
    HomePage home = new HomePage(driver);
    home.open("https://www.selenium.dev/");
    Assert.assertTrue(home.headingVisible());
  }
  @AfterMethod public void tearDown() { if (driver != null) driver.quit(); }
}
