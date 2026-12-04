package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseTest.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginPageTest extends BaseClass {
@Test(groups={"Regression","Master"})
      public void verify_login() {

        try {
            logger.info("*****Test execution started*****");

            // Navigate to home page for every data iteration
            driver.manage().deleteAllCookies();
            driver.get(p.getProperty("url"));

            HomePage hp = new HomePage(driver);

            // Navigate to Login page
            hp.Accountclick();
            hp.clicklogin();

            // Enter login credentials
            LoginPage lp = new LoginPage(driver);

            lp.enteremail(p.getProperty("email"));
            lp.enterpassword(p.getProperty("password"));
            lp.loginbutton();

            // Verify login result
            MyAccountPage rp = new MyAccountPage(driver);
            boolean targetpage = rp.isMyaccountexists();
            Assert.assertTrue(targetpage);
           logger.info("*****Test execution passed*****");

        } catch (Exception e) {
            Assert.fail();
        }

        logger.info("******Execution finished******");
    }
}