package tests;

import com.example.base.BaseTest;
import com.example.pages.CheckoutPage;
import com.example.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void placeOrderWithValidDetails() throws InterruptedException {
        testLogger = extent.createTest("placeOrderWithValidDetails");
        ProductPage pp = new ProductPage(driver);
        pp.addFirstProductToCart();
        Thread.sleep(1000);
        CheckoutPage cop = new CheckoutPage(driver);
        cop.placeOrder();
        // Best-effort assertion: check URL changed or success message present
        String url = driver.getCurrentUrl();
        testLogger.info("URL after placing order: " + url);
        Assert.assertTrue(!url.contains("cart") , "Expected not to stay on cart page after order");
    }
}
