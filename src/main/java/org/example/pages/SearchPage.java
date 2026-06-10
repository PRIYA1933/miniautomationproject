package org.example.pages;
import org.example.utility.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SearchPage {
    WebDriver driver;
    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "twotabsearchtextbox")
    WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    WebElement searchBtn;

    @FindBy(css = "span.a-size-medium.a-color-base")
     List<WebElement> products;

    public void searchProduct(String product) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        searchBox.clear();
        searchBox.sendKeys(product);
        searchBtn.click();
    }

    public ArrayList<String> verifyAllProductsSearch() {
        ArrayList<String>list=new ArrayList<>();
        for (WebElement p : products) {
          String productName=p.getText();
          list.add(productName);
        }
    return list;
    }

     public void addtoCartProduct() throws InterruptedException {
      JavascriptExecutor js = (JavascriptExecutor) driver;
      // Scroll a bit to skip ads/banner
      js.executeScript("window.scrollBy(0,500)");
      // Wait for real products
      WaitUtils.waitForElementToBeVisible(
              driver,
              driver.findElement(By.xpath("//div[@data-component-type='s-search-result']")),
              15
      );
      driver.findElement(By.xpath("(//button[@aria-label='Add to cart'])[1]")).click();
      Thread.sleep(2000);
      driver.findElement(By.xpath("(//button[@aria-label='Add to cart'])[2]")).click();
      Thread.sleep(2000);
  }

     public double getSumOfTwoProductPrices(){
        driver.findElement(By.id("nav-cart-text-container")).click();
        WaitUtils.waitForElementToBeVisible(driver,driver.findElement(By.cssSelector(".sc-item-price-block")),15);
      List<WebElement> prices = driver.findElements(
              By.cssSelector(".sc-item-price-block .a-offscreen")
      );
      // Safety check
      if (prices.size() < 2) {
          throw new RuntimeException("Less than 2 items in cart");
      }
      // First product price
      String p1Text = prices.get(0).getAttribute("innerText")
              .replace("₹", "")
              .replace(",", "")
              .trim();
      double p1 = Double.parseDouble(p1Text);
      // Second product price
      String p2Text = prices.get(1).getAttribute("innerText")
              .replace("₹", "")
              .replace(",", "")
              .trim();
      double p2 = Double.parseDouble(p2Text);
      double sum = p1 + p2;
      System.out.println("P1: " + p1);
      System.out.println("P2: " + p2);
      System.out.println("Sum: " + sum);
      return sum;
}
    public double getSubtotal() {
        String text = driver.findElement(
                        By.cssSelector("#sc-subtotal-amount-activecart")
                ).getText()
                .replace("₹", "")
                .replace(",", "")
                .trim();
        return Double.parseDouble(text);
    }

}



