package TC;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.Home_page;
import pages.Login_page;
import pages.SearchResults_page;
import pages.ProductPage;
import pages.CartPage;

import java.time.Duration;

public class Login_Test1 {
    WebDriver driver;
    Home_page home;
    Login_page login;
    SearchResults_page results;
    ProductPage productDetail;
    CartPage cart;
    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        home = new Home_page(driver);
        login = new Login_page(driver);
        results = new SearchResults_page(driver);
        productDetail = new ProductPage(driver);
        cart = new CartPage(driver);
    }
    @Test(priority = 1)
    public void user_can_login() {
        home.Open_LoginPage();
        login.login("YOUR_EMAIL", "YOUR_PASSWORD");
        Assert.assertTrue(login.login_page_disapera());
    }
    @Test(priority = 2)
    public void user_can_search_for_product() {
        home.Open_searchPage();
        results.searchForProduct("iphone");
        Assert.assertTrue(results.product_is_displayed());
    }
    @Test(priority = 3)
    public void user_can_open_product_and_add_to_cart() {
        results.openProduct();
        productDetail.addToCart();
        productDetail.goToCartPage();
        Assert.assertTrue(cart.cartPageIsDisplayed());
    }
    @Test(priority = 4)
    public void user_can_check_out() {
        cart.proceedToCheckout();
    }
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
