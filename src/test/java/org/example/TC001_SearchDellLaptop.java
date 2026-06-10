package org.example;
import org.example.baseclass.BaseTest;
import org.example.pages.SearchPage;
import org.example.utility.ConfigReader;
import org.example.utility.ScreenShotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;

public class TC001_SearchDellLaptop extends BaseTest {
    @Test
public  void verifyDellLaptopSearch(){
        SearchPage sp=new SearchPage(driver);
        String searchText = ConfigReader.getProperty("searchText");
        sp.searchProduct(searchText);
        ArrayList<String> allOptions = sp.verifyAllProductsSearch();
        System.out.println(allOptions.toString());
        Assert.assertTrue(allOptions.contains("Dell"),"Dell products not found properly");
        ScreenShotUtil.takeScreenShot(driver,"verifyDellLaptop");
    }
}
