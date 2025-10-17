package Website_Demo;

import AbstractComponents.TestComponents.BaseTests;
import org.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class StandAloneTest extends BaseTests
{
   String productName = "ZARA COAT 3";

    @Test(dataProvider="getData", groups = {"Purchase"})
    public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
    {

      //  LandingPage landingPage = launchApplication();
        ProductCatalog productCatalog=  landingPage.LoginApp(input.get("email"), input.get("password"));


        List<WebElement> products = productCatalog.getProductList();
        productCatalog.addProductToCart(input.get("product"));
        CartPage cartPage =productCatalog.goToCart();

        Boolean match = cartPage.verifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        
        CheckOutPage checkOutPage = cartPage.goToCheckout();
        checkOutPage.selectCountry("India");
        ConfirmationPage confirmationPage =  checkOutPage.suubmitOrder();
        String confirm  = confirmationPage.verifyConfirmationmsg();
        Assert.assertTrue(confirm.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

    }

    //To verify is Zara COAT 3 is displyaed in orders page
    @Test(dependsOnMethods = {"submitOrder"})
    public void OrderHistoryTest()
    {
        ProductCatalog productCatalog=  landingPage.LoginApp("tapen@gmail.com","Tapen@123");
        OrderPage orderPage = productCatalog.goToOrders();
       Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
    }

    //Extent reports in HTML

    @DataProvider
    public Object[][] getData() throws IOException
    {

        List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+ "//src//test//java//Data//PurchaseOrder.json");
        return new Object[][]  {{data.get(0)},{data.get(1)}};
    }

}


    /*    HashMap<String,String> map = new HashMap<String,String>();
        map.put("email","tapen@gmail.com");
        map.put("password","Tapen@123");
        map.put("product","ZARA COAT 3");

        HashMap<String,String> map1 = new HashMap<String,String>();
        map1.put("email","Rutuja@gmail.com");
        map1.put("password","Rutuja@123");
        map1.put("product","ZARA COAT 3");
*/