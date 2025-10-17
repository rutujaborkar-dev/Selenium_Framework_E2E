package AbstractComponents;

import org.CartPage;
import org.OrderPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent
{
    WebDriver driver;
    public AbstractComponent(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css ="[routerlink*='cart']")
    WebElement cart_button;

    @FindBy(css ="[routerlink*='myorders']")
    WebElement orderHeader;
    //wait for method to appear

    public void waitForElementToAppear(By findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    //method for going into the cart
    public CartPage goToCart()
    {
        cart_button.click();
        CartPage cartPage = new CartPage(driver);
        return new CartPage(driver);
    }

    public OrderPage goToOrders()
    {
        orderHeader.click();
        OrderPage OrderPage = new OrderPage(driver);
        return OrderPage;
    }

    public void waitForElementToDisappear(WebElement ele)
    {
        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(ele));
    }

    public void waitForWebElementToAppear(WebElement findBy)
    {
        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(findBy));

    }
}
