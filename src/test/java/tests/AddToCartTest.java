package tests;

import com.example.base.BaseTest;
import com.example.pages.CartPage;
import com.example.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

	@Test
	public void addSingleItemToCart() throws InterruptedException {

	    testLogger = extent.createTest("addSingleItemToCart");

	    ProductPage pp = new ProductPage(driver);
	    pp.addFirstProductToCart();

	    // Wait for cart update
	    Thread.sleep(1500);

	    CartPage cp = new CartPage(driver);

	    int count = cp.getCartCount();
	    testLogger.info("Cart count after add: " + count);

	    Assert.assertTrue(count > 0, "Cart should have at least 1 item");
	}

}
