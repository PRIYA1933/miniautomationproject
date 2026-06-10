package org.example;
import org.example.pages.SearchPage;
import org.example.utility.ConfigReader;
import org.example.utility.ScreenShotUtil;
import org.testng.annotations.Test;
import org.example.baseclass.BaseTest;
import org.testng.Assert;

public class TC03_Add2LaptopValidateCartTotal extends BaseTest {
    @Test
    public void ValidateCartTotalL() throws InterruptedException {
        // Add 2 Dell laptops
        SearchPage sp = new SearchPage(driver);
        String searchText = ConfigReader.getProperty("searchText");
        sp.searchProduct(searchText);
        sp.addtoCartProduct();
        System.out.println(" 2 Dell products added to cart successfully");
        double expected = sp.getSumOfTwoProductPrices();
        double actual = sp.getSubtotal();

        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        Assert.assertEquals(actual, expected,"Price mismatch");
        System.out.println("Subtotal validated successfully");
        ScreenShotUtil.takeScreenShot(driver,"ValidateCartTotalL");
            }
        }




