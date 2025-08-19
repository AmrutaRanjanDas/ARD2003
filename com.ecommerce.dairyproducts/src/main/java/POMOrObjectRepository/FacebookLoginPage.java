package POMOrObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FacebookLoginPage {
	//DECLARATION
	@FindBy(id="email") private WebElement untbx;
	
	@FindBy(id="pass") private WebElement pwtbx;
	
	@FindBy(name="login") private WebElement lginbtn;
	
	@FindBy(id="u_0_6_QO") private WebElement frgtlnk;
	
	@FindBy(css="fb_logo _8ilh img") private WebElement img;
	
	@FindBy(className = "_8eso") private WebElement info;
	
	@FindBy(className = "_8esh") private WebElement CPFBBC;
	
	//initialization
	
	public FacebookLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtbx() {
		return pwtbx;
	}

	public WebElement getLginbtn() {
		return lginbtn;
	}

	public WebElement getFrgtlnk() {
		return frgtlnk;
	}

	public WebElement getImg() {
		return img;
	}

	public WebElement getInfo() {
		return info;
	}

	public WebElement getCPFBBC() {
		return CPFBBC;
	}
	

}
