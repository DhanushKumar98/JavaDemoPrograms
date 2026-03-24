package part2.com.saucedemo.test.products;

import part2.com.saucedemo.base.BaseTest;
import com.saucedemo.pages.ProductsPage;

import static org.testng.Assert.*;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {


    @Test
    public void testProductsHeaderIsDisplayed(){
        ProductsPage productsPage = loginPage
                .logIntoApplication("standard_user","secret_sauce");
        assertTrue(productsPage.isProductsHeaderDisplayed(),"\n Products Header is Not Displayed \n ");
    }





}
