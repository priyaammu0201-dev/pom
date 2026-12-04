package testCases;

import org.testng.annotations.Test;

import org.testng.Assert;

import baseTest.BaseClass;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;

public class TC001_RegistrationPageTest extends BaseClass{

        @Test(groups={"Regression","Master"})
        public void login(){
logger.info("*****Test execution started*****");
           
try{
    HomePage hp = new HomePage(driver);
            hp.Accountclick();
            hp.clickregister();
            RegistrationPage rp = new RegistrationPage(driver);
            rp.setfirstname(randomeString());
            rp.setlastname(randomeString());
            logger.info("*****name entered successfully****");
            rp.setemail(randomeString() + "@gmail.com");
            rp.settelephonenum(randomeNumber());
            String password = randomeAlphaNumber() + "@#";
            rp.setpassword(password);
            rp.confirmpassword(password);
            logger.info("*****password entered successfully*****");
            rp.checkbox1(null);
            rp.checkbox2(null);
            rp.continuebtn(null);
            String confirmedmessage = rp.getconfirmationmessage();
            Assert.assertEquals(
                    confirmedmessage,
                    "Your Account Has Been Created!",
                    "Unexpected account creation confirmation"
            );
            logger.info("message created successfully");
        }
            catch(Exception e){
                Assert.fail("Registration test failed: " + e.getMessage(), e);

            }
            logger.info("*****test execution finished*****");



        }

    

    
    
}
