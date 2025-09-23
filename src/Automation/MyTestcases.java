package Automation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestcases extends MyData{
	
	Connection con ; 
	
	Statement stmt ; 
	
	ResultSet rs ; 
	
	WebDriver driver =new EdgeDriver();
	String myWebsite="https://automationteststore.com/";
	String signuppage="https://automationteststore.com/index.php?rt=account/create";
	
	@BeforeTest
	public void mySetup() throws SQLException {
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","P@ssw0rd");

		driver.get(myWebsite);
		driver.manage().window().maximize();
driver .manage().timeouts().implicitlyWait(Duration.ofSeconds (3));
	
	}
	



	@Test(priority=1,enabled=false)
	public void SignupTest() throws InterruptedException {
		driver.navigate().to(signuppage);
		
		// static 
//		String [] firstNames = {"shatha","zainab","ayham","abdulrahman","ammar","sana"};
//
//		
//		// dynamic 
//		List<String> mycolors = new ArrayList<String>();
//		
//		
//		mycolors.add("green"); 
//		mycolors.add("blue"); 
//		
//		System.out.println(firstNames[0]);
//		System.out.println(mycolors.get(0));
		
		// Webelements
		WebElement FirstName = 	driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastName = 	driver.findElement(By.id("AccountFrm_lastname")); 
		WebElement Email = 	driver.findElement(By.id("AccountFrm_email")); 
		WebElement Telephone = driver.findElement(By.id("AccountFrm_telephone"));
		WebElement TheFax = driver.findElement(By.id("AccountFrm_fax"));
		WebElement AddressOne = driver.findElement(By.id("AccountFrm_address_1"));
		
		WebElement Thecountry = driver.findElement(By.id("AccountFrm_country_id"));	
		WebElement TheState = driver.findElement(By.id("AccountFrm_zone_id"));
		Select mySelectElementForcountry = new Select(Thecountry); 
		Select mySelectElementForState = new Select(TheState); 

		
		mySelectElementForcountry.selectByIndex(108);
		Thread.sleep(2000);
		//mySelectElementForState.selectByIndex(7);
		//mySelectElementForState.selectByValue("1709");
		//mySelectElementForState.selectByVisibleText("Al Balqa'");
		
		mySelectElementForState.selectByIndex(theSelectStateIndex);
//How to fill the city 
		List<WebElement> AlltheStates = TheState.findElements(By.tagName("option"));

		String theCity = AlltheStates.get(theSelectStateIndex).getText();

		WebElement TheCityInput = driver.findElement(By.id("AccountFrm_city"));

		WebElement ThePostalCode = driver.findElement(By.id("AccountFrm_postcode"));

		WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));

		WebElement ThePassword = driver.findElement(By.id("AccountFrm_password"));
		WebElement TheConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));

		WebElement AgreeCheckBox = driver.findElement(By.id("AccountFrm_agree"));

		WebElement CountinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));

		//               Actions 
		
		FirstName.sendKeys(TheFirstName);
		LastName.sendKeys(TheLastName);
		Email.sendKeys(TheEmail);
		Telephone.sendKeys(TelePhone);
		TheFax.sendKeys(TheFaxNumber);
		AddressOne.sendKeys(TheAddressOne);
		TheCityInput.sendKeys(theCity);

		ThePostalCode.sendKeys(postalCode);

		LoginName.sendKeys(LOGINAME);
		ThePassword.sendKeys(Password);
		TheConfirmPassword.sendKeys(Password);
		AgreeCheckBox.click();
		CountinueButton.click();
		Thread.sleep(5000);
		String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();

		// test case ( بتقارن القيمة الحقيقة بالمتوقعة وبتشتغل زي ال if )
		Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);
	}
	
	@Test (priority = 2,enabled=false)
	public void LogoutTest() throws InterruptedException {
		
		Thread.sleep(2000);
		
		//for logout we use linkText or Prtiallinktext when tag name is <ahref>
		
		driver.findElement(By.partialLinkText("Logo")).click();;
		
		
		//System.out.println(driver.getPageSource()); this line print the html of the page 
		// contains retrieve boolean 
		boolean ActualValueForLogout = driver.getPageSource().contains(TheLogoutMessage);
		
		//System.out.println(ActualValueForLogout);
		

		Assert.assertEquals(ActualValueForLogout, true);
	}
	
	@Test (priority=3,enabled=false)
	public void login() throws InterruptedException {
		// طرق لاختيار عنصر ال login
		
		//driver.findElement(By.linkText("Login or register")).click();
		//driver.findElement(By.xpath("//a[@href='https://automationteststore.com/index.php?rt=account/login']")).click();
		
		//css selector from tool selector hub
		
		driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a")).click();
        
		
		WebElement LoginNameInput = driver.findElement(By.id("loginFrm_loginname"));	
		WebElement LoginPasswordInput = driver.findElement(By.id("loginFrm_password"));
		//css selector from tool selector hub
		WebElement LoginButton =driver.findElement(By.cssSelector("button[title='Login']"));

		
		
		LoginNameInput.sendKeys(LOGINAME);
		LoginPasswordInput.sendKeys(Password);
		
		Thread.sleep(5000);
		
		LoginButton.click();

		boolean ActualVlaue = driver.getPageSource().contains(welcomemessage);
		boolean Expectedvalue = true ; 
		
		Assert.assertEquals(ActualVlaue, Expectedvalue);
	}
	
	@Test(priority=4)
	public void Additems() {
		
	driver.navigate().to(myWebsite);
	
	List<WebElement> AllItems = driver.findElements(By.className("prdocutname"));
	
	int RandomIndexForTheItem = rand.nextInt(AllItems.size());
	
	AllItems.get(RandomIndexForTheItem).click();
	
	// logic one هنا دائما يختار المقاس الاول
	
	//if(driver.getCurrentUrl().contains("product_id=116"))
	//{
	//WebElement availableoption =driver .findElement(By.id("option344747"));
	//availableoption.click();
	//}
	
	//logic two
	while ((driver.getPageSource().contains("Out of Stock"))||(driver.getCurrentUrl().contains("product_id=116"))) {
		
		driver.navigate().back();
		List<WebElement> AlternativeItems = driver.findElements(By.className("prdocutname"));
		//int AlternativeItem = rand.nextInt(AlternativeItems.size());
		AlternativeItems.get(15).click();
		
	}
	
	WebElement AddtocartButton = driver .findElement(By.cssSelector(".cart"));
	AddtocartButton.click();
	
	
	
	System.out.println(driver.getCurrentUrl());
		
		
		
	}
	
	@AfterTest 
	public void AfterMyTest() {
		//driver.quit(); to close all tabs
		//driver.close(); close current tab
	}

}
