package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class RegistrationPage extends BasePage {

    public RegistrationPage(WebDriver driver){

    super(driver);
    }

@FindBy(xpath="//input[@name='firstname']")
WebElement txtfirstname;
@FindBy(xpath="//input[@name='lastname']")
WebElement txtlastname;
@FindBy(xpath="//input[@id='input-email']")
WebElement txtemail;
@FindBy(xpath="//input[@id='input-telephone']")
WebElement txttelephone;
@FindBy(xpath="//input[@id='input-password']")
WebElement txtpassword;
@FindBy(xpath="//input[@id='input-confirm']")
WebElement txtconfirmpassword;
@FindBy(xpath="//input[@name='newsletter']")
WebElement btncheck;
@FindBy(xpath="//input[@type='checkbox']")
WebElement btnagree;
@FindBy(xpath="//input[@type='submit']")
WebElement btncontinue;
@FindBy(xpath="//div[@id='content']//h1")
WebElement confirmmsg;

public void setfirstname(String fname){
    txtfirstname.sendKeys(fname);
}
public void setlastname(String lname){
    txtlastname.sendKeys(lname);
}
public void setemail(String email){
    txtemail.sendKeys(email);
}
public void settelephonenum(String tel){
    txttelephone.sendKeys(tel);
}
public void setpassword(String pw){
    txtpassword.sendKeys(pw);
}
public void confirmpassword(String cpw){
    txtconfirmpassword.sendKeys(cpw);
}
public void checkbox1(String cb1){
    btncheck.click();
}
public void checkbox2(String cb2){
    btnagree.click();
}
public void continuebtn(String ct){
    btncontinue.click();
}

public String getconfirmationmessage(){
    return confirmmsg.getText();
}

}



    

