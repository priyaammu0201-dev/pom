package testCases;

import utilities.DataProvider;

import org.testng.annotations.Test;
import org.testng.Assert;

import baseTest.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC003_DataDrivenTest extends BaseClass {

@Test(dataProvider = "LoginPage", dataProviderClass = DataProvider.class,groups={"sanity","Regression","Master"},
      invocationTimeOut = 60000)    
      public void verify_login(String eml, String pw, String exp) {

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

            lp.enteremail(eml);
            lp.enterpassword(pw);
            lp.loginbutton();

            // Verify login result
            MyAccountPage rp = new MyAccountPage(driver);

            boolean loggedIn = rp.isMyaccountexists();
            boolean expectedLogin = exp.equalsIgnoreCase("valid");

            Assert.assertEquals(
                    loggedIn,
                    expectedLogin,
                    "Login result did not match expected scenario: " + exp
            );

            // Logout only when login is successful
            if (loggedIn) {
                hp.Accountclick();
                hp.clicklogout();
            }

            logger.info("*****Test execution passed*****");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed: " + e.getMessage());
        }

        logger.info("******Execution finished******");
    }
}