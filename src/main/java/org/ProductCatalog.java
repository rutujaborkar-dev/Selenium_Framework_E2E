package org;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;


public class ProductCatalog extends AbstractComponent
{
    WebDriver driver;

    public ProductCatalog(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
  // List <WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
    @FindBy(css =".mb-3")
    List<WebElement> products;

    @FindBy(css =".ng-animating")
    WebElement spinner;

    By ProductsBy = By.cssSelector(".mb-3");
    By addTOcart = By.cssSelector(".card-body button:last-of-type");
    By toastmsg = By.cssSelector("#toast-container");


    public List<WebElement> getProductList()
    {
        waitForElementToAppear(ProductsBy);
        return products;
    }

    public WebElement getProductByName(String ProductName)
    {
       WebElement prod = getProductList().stream().filter(product ->
               product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
       return prod;
    }

    public void addProductToCart(String ProductName)
    {
        WebElement prod = getProductByName(ProductName);
        prod.findElement(addTOcart).click();
        waitForElementToAppear(toastmsg);
        waitForElementToDisappear(spinner);
    }

}
