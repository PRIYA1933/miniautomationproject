package org.example;
import org.example.baseclass.BaseTest;
import org.example.pages.SearchPage;
import org.example.utility.ConfigReader;
import org.example.utility.ScreenShotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC04_Add2MobileValidateCartTotal extends BaseTest {
    @Test
    public void ValidateCartTotal() throws InterruptedException {
        SearchPage sp = new SearchPage(driver);
        //  Add 2 Motorola mobiles
        String searchText = ConfigReader.getProperty("searchText1");
         sp.searchProduct(searchText);
         sp.addtoCartProduct();
        System.out.println(" 2 Motorola products added to cart successfully");

        double expected = sp.getSumOfTwoProductPrices();
        double actual = sp.getSubtotal();

        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        Assert.assertEquals(actual, expected,"Price mismatch");
        System.out.println("Subtotal validated successfully");
        ScreenShotUtil.takeScreenShot(driver,"ValidateCartTotal");
    }

}
