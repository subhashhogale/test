package xcv;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginlandingpage {
	
	
	//WebDriver driver;
	
	@FindBy(xpath="//a[@id='login_Layer']") private WebElement first_login;
    @FindBy(xpath="(//input[@type='text'])[1]") private WebElement email;
    @FindBy(xpath="(//input[@type='password'])[1]") private WebElement password;
    @FindBy(xpath="//button[text()='Login']") private WebElement second_login;
    
    
    
    @FindBy(xpath="//img[@class='nI-gNb-icon-img']")private WebElement profile;
    @FindBy(xpath="//a[@title='Logout']")private WebElement logout;
    
  
    
    public loginlandingpage(WebDriver driver) 
    {
    
        PageFactory.initElements(driver, this);
    }

    // Actions
    
    public void clickLogin1()
    {

    	first_login.click();
        
    }
   
    public void enterUsername(String user)
    {
    	email.sendKeys(user);
    }

    public void enterPassword(String pass)
    {
    	password.sendKeys(pass);
      
    }
    public void clickLogin2()
    {

    	second_login.click();
    	
    }
    public void clickprofile() {
    	 profile.click();
    }
    public void clicklogout() {
    	logout.click();
   }
}
