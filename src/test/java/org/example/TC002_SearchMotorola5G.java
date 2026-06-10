package org.example;
import org.example.baseclass.BaseTest;
import org.example.pages.SearchPage;
import org.example.utility.ConfigReader;
import org.example.utility.ScreenShotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;
public class TC002_SearchMotorola5G extends BaseTest {
    @Test
    public  void verifyMotorolaProducts(){
        SearchPage sp=new SearchPage(driver);
        String searchText1 = ConfigReader.getProperty("searchText1");
        sp.searchProduct(searchText1);
        ArrayList<String> allOptions = sp.verifyAllProductsSearch();
        System.out.println(allOptions.toString());
        Assert.assertTrue(allOptions.contains("Motorola"),"Motorola products not found properly");
        ScreenShotUtil.takeScreenShot(driver,"verifyMotorolaProducts");
    }
}
