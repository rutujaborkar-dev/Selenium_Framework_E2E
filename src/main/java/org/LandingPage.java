package org;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponent
{
    WebDriver driver;

    public LandingPage(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
  // WebElement userEmail =  driver.findElement(By.id("userEmail"))
    @FindBy(id ="userEmail")
    WebElement userEmail;

    //driver.findElement(By.id("userPassword"))
    @FindBy(id ="userPassword")
    WebElement userPassword;

    //for login
    @FindBy(id ="login")
    WebElement sumbit_button;

    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    public void goTo()
    {
        driver.get("https://rahulshettyacademy.com/client");
    }
    public ProductCatalog LoginApp(String email, String password)
    {
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        sumbit_button.click();
        return new ProductCatalog(driver);
    }

    public String getErrorMessage()
    {
        waitForWebElementToAppear(errorMessage);
        errorMessage.getText();
        return errorMessage.getText();
    }
}
