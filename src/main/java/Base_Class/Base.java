package Base_Class;
import java.io.File;
import java.time.Duration;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base {
	protected static WebDriver driver;
	public static WebDriver  launchBrowser(String browserName) {
	try {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}else if(browserName.equalsIgnoreCase("edge")){
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		}catch(Exception e) {
			Assert.fail("Error occured: DURING BROWSER LAUNCH");		
		}
	return driver;
	}
	
	protected static void launchUrl(String Url) {
		try {
			driver.get(Url);
		}catch (Exception e) {
			Assert.fail("ERROR:OCCUR get URL");
		}		
		}
	protected static void passInput(WebElement element,String input) {
		try {
			element.sendKeys(input);
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR PASS INPUT");
			
		}
	}
	
	protected static void clickElement(WebElement element) {
		try {
			element.click();
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR DURING ELEMENT CLICKING");
		}
	}
	protected static void terminateBrowser() {
		try {
			driver.quit();
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR Terminate Browser");
			
		}
	}
	protected static void closetab() {
		try {
			driver.close();
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR close tab");
		}
	}
	protected static void navigationTo(String Url) {
		try {
			driver.navigate().to(Url);
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR close tab");
		}
	}
	
		protected static void deselectOptions(WebElement element,String type,String value) {
			try {
				Select select=new Select(element);
				if(type.equalsIgnoreCase("text")) {
				select.deselectByVisibleText(value);
				}else if (type.equalsIgnoreCase("index")) {
					select.deselectByIndex(Integer.parseInt(value));
				}else if (type.equalsIgnoreCase("value")) {
					select.deselectByValue(value);
				}
			}catch(Exception e) {
						Assert.fail("ERROR:OCCUR DURING VALUE DESELECTION");
					}
				}
	protected static void forward() {
		try {
			driver.navigate().forward();
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR DURING forward");
		}
		}
	protected static void backward() {
		try {
			driver.navigate().back();
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR DURING BACKWARD");
		}
		}
	protected static void refresh() {
		try {
			driver.navigate().refresh();
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR DURING refresh");
		}
		}
	protected static void selectDropDownOption(WebElement element,String type,String value) {
		try {
			Select select=new Select(element);
			if(type.equalsIgnoreCase("visibletext")) {
				select.selectByVisibleText(value);
				}
				else if(type.equalsIgnoreCase("value")) {
					select.selectByValue(value);
				}
				else if(type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			}
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR SELECT DROPDOWN OPTION");
		}
		}
	
	protected static void deselectDropDownOption(WebElement element,String type,String value) {
		try {
			Select select=new Select(element);
			if(type.equalsIgnoreCase("visibletext")) {
				select.deselectByVisibleText(value);
				}
				else if(type.equalsIgnoreCase("value")) {
					select.deselectByValue(value);
				}
				else if(type.equalsIgnoreCase("index")) {
				select.deselectByIndex(Integer.parseInt(value));
			}
		}catch(Exception e) {
			Assert.fail("ERROR:OCCUR DESELECT DROPDOWN OPTION");
		}
		}
	
protected static void checkMultiple(WebElement element) {
	try {
		Select select=new Select(element);
		boolean multiple=select.isMultiple();
		System.out.println(multiple);
	}catch(Exception e) {
		Assert.fail("ERROR OCCUR DURING CHECK MULTIPLE");
	}
}
protected static void firstSelectOptions(WebElement element){
	try {
		Select select=new Select(element);
		WebElement firstSelectOptions = select.getFirstSelectedOption();
		System.out.println(firstSelectOptions);
	}catch(Exception e) {
		Assert.fail("ERROR OCCUR firstSelectOptions");
	}
}
protected static void allSelectOptions(WebElement element){
	try {
		Select select=new Select(element);
		List<WebElement> allSelectOptions =select.getAllSelectedOptions();
		System.out.println(allSelectOptions);
	}catch(Exception e) {
		Assert.fail("ERROR OCCUR ALLSelectOptions");
	}
}
protected static void fetchOptions(WebElement element){
	try {
		Select select=new Select(element);
		List<WebElement>getOptions = select.getOptions();
		System.out.println(getOptions);
	}catch(Exception e) {
		Assert.fail("ERROR OCCUR fetchOptions");
	}
}
protected static void fetchTitle(){
	try {
		String title=driver.getTitle();
		System.out.println(title);
	}catch(Exception e) {
		Assert.fail("ERROR OCCUR fetch title");
	}
}
protected static void currentUrl(){
	try {
		String title=driver.getCurrentUrl();
		System.out.println(title);
	}catch(Exception e) {
		Assert.fail("ERROR OCCUR current Url");
	}
}
protected static void statusOfElements(WebElement element,String type) {
	try {
		if(type.equalsIgnoreCase("selected")) {
			boolean selected=element.isSelected();
			System.out.println(selected);
			}
			else if(type.equalsIgnoreCase("enabled")) {
				boolean enabled=element.isEnabled();
				System.out.println(enabled);	
			}
			else if(type.equalsIgnoreCase("displayed")) {
				boolean displayed=element.isDisplayed();

				System.out.println(displayed);
		}
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR status of element");
	}
	}
protected static void simpleAlert() {
	try {
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR SIMPLE ALERT");
	}
	}

protected static void confirmAlert(String text) {
	try {
		Alert alert=driver.switchTo().alert();
		if(text.equalsIgnoreCase("accept")) {
		alert.accept();
	}
	else if(text.equalsIgnoreCase("dismiss")) {
		alert.dismiss();
	}
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR CONFIRM ALERT");
	}
	}
protected static void promptAlert(String value) {
	try {
		Alert alert=driver.switchTo().alert();
		alert.sendKeys(value);
		alert.accept();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR PROMPT ALERT");
	}
	}
protected static void alertText() {
	try {
		Alert alert=driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR ALERT TEXT");
	}
	}
protected static void mouseRightClickOnElement(WebElement element) {
	try {
		Actions actio= new Actions(driver);
		actio.contextClick(element).perform();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR MOUSE Right CLICK");
	}
	}
protected static void mouseClickOnElement(WebElement element) {
	try {
		Actions actio= new Actions(driver);
		actio.click(element).perform();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR MOUSE CLICK");
	}
	}
protected static void mouseDoubleClickOnElement(WebElement element) {
	try {
		Actions actio= new Actions(driver);
		actio.doubleClick(element).perform();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR MOUSE DOUBLE CLICK");
	}
	}
protected static void mouseDragAndDrop(WebElement source,WebElement target) {
	try {
		Actions actio= new Actions(driver);
		actio.dragAndDrop(source, target).perform();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR MOUSE DRAG AND DROP");
	}
	}
protected static void mouseScroll(WebElement element) {
	try {
		Actions actio= new Actions(driver);
		actio.scrollToElement(element).perform();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR MOUSE DRAG AND DROP");
	}
	}
protected static void implicitWait(long seconds) {
	try {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR IMPLICIT WAIT");
	}
	}
protected static void explicitWait(WebElement element,String input,long seconds) {
	try {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(seconds));
		if(input.equalsIgnoreCase("visibilityof")) {
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		else if(input.equalsIgnoreCase("invisibilityof")) {
			wait.until(ExpectedConditions.invisibilityOf(element));
		}else if(input.equalsIgnoreCase("AlertIsPresent")) {
			wait.until(ExpectedConditions.alertIsPresent());
		}else if(input.equalsIgnoreCase("ElementIsClickable")) {
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR EXPLICIT WAIT");
	}
	}
protected static void frameIndex(int index) {
	try {
		driver.switchTo().frame(index);
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR frame index");
	}
	}
protected static void frameIdOrName(String value) {
	try {
		driver.switchTo().frame(value);
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR frame by id or name");
	}
	}
protected static void parentFrame() {
	try {
		driver.switchTo().parentFrame();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR parent frame ");
	}
	}
protected static void defaultFrame() {
	try {
		driver.switchTo().defaultContent();
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR DEFAULT CONTENT");
	}
	}
protected static void windowHandle(int num) {
	try {
		List<String>allWindow=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(allWindow.get(num));
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR WINDOW HANDLING");
	}
	}
protected static void clickByJS(WebElement element) {
	try {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",element);
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR CLICK BY JAVASCRIPT");
	}
}
protected static void scrollup(int range) {
	try {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,-arguments[0]);",range);
	}catch(Exception e) {
		Assert.fail("ERROR:OCCUR SCROLL UP");
	}
}
 protected static void takeScreenshot(String name) {
    try {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\srila\\eclipse-workspace\\Maven_Proj\\screenshot");
        FileHandler.copy(source, dest);
    } catch (Exception e) {
        Assert.fail("ERROR: UNABLE TO TAKE THE SCREENSHOT");
    }
}
}



	

	


	
