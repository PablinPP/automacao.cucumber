package elementos;

import org.openqa.selenium.By;

public class Elementos {

	
	private By username = By.xpath("//input[@id='user-name']");
	private By password = By.xpath("//input[@id=\'password\']");
	private By login = By.xpath("//input[@id=\'login-button\']");
	private By homeTxt = By.xpath("//span[@data-test='title']");
	private By ErrorPass = By.xpath("//div[@class='error-message-container error']"); 
	private By errorUsers = By.xpath(null);

	public By getUsername() {
		return username;
	}

	public By getPassword() {
		return password;
	}

	public By getLogin() {
		return login;
	}

	public By getHomeTxt() {
		return homeTxt;
	}

	public By getErrorPass() {
		return ErrorPass;
	}
}
