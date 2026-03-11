package com.automationexercise.Tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automationexercise.Base.BaseClass;
import com.automationexercise.Utils.ConfigReader;
import com.automationexercise.Utils.ExtentManager;
import com.automationexercise.Utils.AssertX;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.pages.RegistrationPage;
import com.automationexercise.pages.ContactUspage;
import com.automationexercise.pages.ProductPage;

import java.lang.reflect.Method;

public class Tests extends BaseClass {

    private String baseurl;
    private HomePage homepage;
    private LoginPage loginpage;
    private RegistrationPage regpage;
    private ContactUspage contactpage;
    private ProductPage productpage;
    

    String userName            = "sundar";
    String HomeText            = "Home";
    String expectedsignupText  = "New User Signup!";
    String expectedlogintext   = "Login to your account";
    String expectedregTitle    = "ENTER ACCOUNT INFORMATION";
    String acccreatedexpected  = "ACCOUNT CREATED!";
    String accdeletedexpected  = "ACCOUNT DELETED!";
    String expectedloginfailedtest = "Your email or password is incorrect!";
    String expectedexistingemailtext = "Email Address already exist!";
    String expectedtextcontactpage = "GET IN TOUCH";
    String expectedtestcasepagetext ="TEST CASES";
    String expectedproductpageurl ="https://automationexercise.com/products";
    String expectedsuccessforcontact = "Success! Your details have been submitted successfully.";
    String expectedsearchurl ="https://automationexercise.com/products?search=top";

    String visibleHome, visibleUser, actualacccreated, actualaccdeleted, actuallogintext,actualloginerrortext,
    		actualexistingemailtext,axtualTextcontactpage,actualtestcasepagetext,actualproductpageurl,
    		actualsuccessforcontact,actualsearchurl;

    @BeforeMethod
    public void setup(Method method) {
        // 1) Start ONE html for THIS test method
        ExtentManager.startPerTestReport("ExtentReports", method.getName());

        initdriver();

        baseurl = ConfigReader.get("url");
        driver.get(baseurl);

        homepage  = new HomePage(driver);
        loginpage = new LoginPage(driver);
        regpage   = new RegistrationPage(driver);
        contactpage = new ContactUspage(driver);
        productpage = new ProductPage(driver); 
    }

    @AfterMethod
    public void teardown() {
        // 2) Flush/close THIS test's report file
        ExtentManager.endPerTestReport();
      //  closedriver();
    }

    @Test(priority =1)
    public void registration() {

        visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");

        homepage.clicklogin();

        String actualsignupText = loginpage.assertSignupText();
        AssertX.equals(actualsignupText, expectedsignupText, "Sign up header is displayed");

        loginpage.entername(userName);
        loginpage.enteremail("sundar1@gmail.com");
        loginpage.cliksignin();

        String actualregTitle = regpage.assertTitle();
        AssertX.equals(actualregTitle, expectedregTitle, "Registration title is visible");

        regpage.selecttitle("mr");
        regpage.enterpassword("Sundar@123");
        regpage.selectday("11");
        regpage.selectmonth("March");
        regpage.selectyear("2003");
        regpage.clicknewsletter();
        regpage.clicksploffer();
        regpage.enterfirstname("sundar");
        regpage.enterlastname("S");
        regpage.entercompany("ss");
        regpage.enteradd1("kodathi");
        regpage.enteradd2("gate");
        regpage.selectcountry("India");
        regpage.enterstate("karnataka");
        regpage.entercity("bangalore");
        regpage.entercode("123456");
        regpage.enternumber("8901234567");
        regpage.clickCreateAcc();

        actualacccreated = regpage.assertAccountCreated();
        AssertX.equals(actualacccreated, acccreatedexpected, "Account created text is visible");

        regpage.clickafteracccreated();

        visibleUser = homepage.assertHomePage();
        AssertX.equals(visibleUser, userName, "Logged user name matches");

        homepage.clickdeleteacc();

        actualaccdeleted = homepage.assertDeletion();
        AssertX.equals(actualaccdeleted, accdeletedexpected, "Account deleted text is visible");

        homepage.continuedelete();
    }

    @Test(priority =2)
    public void loginwithcorrectuser() {

        visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");

        homepage.clicklogin();

        actuallogintext = loginpage.logintext();
        AssertX.equals(actuallogintext, expectedlogintext, "Login page is visible");

        loginpage.enterusername("sstravels@gmail.com", "Sundar@123");
        loginpage.clicklogin();

        visibleUser = homepage.assertHomePage();
        AssertX.equals(visibleUser, userName, "Logged user name matches");
    }
    @Test(priority =3)
    public void loginwithnincoreectuser() {
    	 visibleHome = homepage.asserthome();
         AssertX.equals(visibleHome, HomeText, "Home page is visible");
         
         homepage.clicklogin();

         actuallogintext = loginpage.logintext();
         AssertX.equals(actuallogintext, expectedlogintext, "Login page is visible");


         loginpage.enterusername("sstravels@gmail.com", "Sndar@123");
         loginpage.clicklogin();
         
         actualloginerrortext = loginpage.errortext();
         AssertX.equals(actualloginerrortext,expectedloginfailedtest , "login system works");

    }
    @Test(priority =4)
    public void logoutuser() {
    	 visibleHome = homepage.asserthome();
         AssertX.equals(visibleHome, HomeText, "Home page is visible");
         
         homepage.clicklogin();

         actuallogintext = loginpage.logintext();
         AssertX.equals(actuallogintext, expectedlogintext, "Login page is visible");


         loginpage.enterusername("sstravels@gmail.com", "Sundar@123");
         loginpage.clicklogin();
         
         visibleUser = homepage.assertHomePage();
         AssertX.equals(visibleUser, userName, "Logged user name matches");
         
         homepage.clicklogout();
         actuallogintext = loginpage.logintext();
         AssertX.equals(actuallogintext, expectedlogintext, "Login page is visible");
         
         }
    
    @Test(priority =5)
    public void registerexistingmail() {
    	visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        
        homepage.clicklogin();
        
        String actualsignupText = loginpage.assertSignupText();
        AssertX.equals(actualsignupText, expectedsignupText, "Sign up header is displayed");
        
        loginpage.entername(userName);
        loginpage.enteremail("sstravels@gmail.com");
        loginpage.cliksignin();
        
        actualexistingemailtext = loginpage.existingemail();
        AssertX.equals(actualexistingemailtext, expectedexistingemailtext, "existing email error is displayed");
        
    }
    
    @Test(priority =6)
    public void contacts() {
    	visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        
        homepage.clickcontactus();
        
        axtualTextcontactpage = contactpage.contactpagetext();
        AssertX.equals(axtualTextcontactpage, expectedtextcontactpage, "contact us page is displayed");
        
        contactpage.enterdetails("sundar", "sundar@gmail.com", "contact","contact for query");
        
        contactpage.submitbutton();
        
        contactpage.clickOkOnPopup();
        
        actualsuccessforcontact = contactpage.successMessage();
        AssertX.equals(actualsuccessforcontact,expectedsuccessforcontact , "contact us page is displayed");
        
        contactpage.clickhomebutton();
        
        visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        
        
        
        
    }
    
    @Test(priority =7)
    public void testcasepage() {
    	visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        
        homepage.testcalseclick();
        
        //contactpage.closeGoogleAdIfPresent();
        
        actualtestcasepagetext= contactpage.testpageverify();
        AssertX.equals(actualtestcasepagetext, expectedtestcasepagetext, "test case page is displayed");
        
    }
    
    @Test(priority =8)
    public void productlist() throws InterruptedException {
    	visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        //contactpage.closeGoogleAdIfPresent();
        homepage.clickproducts();
        //contactpage.closeGoogleAdIfPresent();
        //actualproductpageurl = productpage.productpageurl();
        //AssertX.equals(actualproductpageurl, expectedproductpageurl, "product page is displayed");
        productpage.viewproduct();
      
        
       }
    @Test(priority =9)
    public void productsearch() {
    	visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        
        homepage.clickproducts();
        
        productpage.search("top");
        
        actualsearchurl = productpage.productpageurl();
        AssertX.equals(actualsearchurl,expectedsearchurl , "product seached");
        
    }
    @Test(priority =10)
    public void subscription() {
    	visibleHome = homepage.asserthome();
        AssertX.equals(visibleHome, HomeText, "Home page is visible");
        
        homepage.subscriptionmail("sundar@gmail.com");
    }
    
}