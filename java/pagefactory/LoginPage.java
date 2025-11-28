package pagefactory;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.List;

import org.checkerframework.checker.units.qual.Force;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

 public class LoginPage {
	
	private Page page;
	
	public LoginPage(Page page) {
		this.page = page;
	}
	
	private String username = "//label[text()='Username']//following::input[@name='username']";
	private String password = "//label[text()='Password']//following::input[@name='password']";
    private String login = "//button[contains(.,'Login')]";
    private String checkbox = "//td[text()='Levis Shirt']/preceding::td/input";
    
    public void enterUsername(String username) {
    	page.fill(this.username, username);
    }
	
    
    public void enterPassword(String pass) {
    	page.fill(this.password, pass);
    }
	
    public void clickOnLogin() {
    	page.click(this.login);
    }
    
    public void acceptPopup() {
    	page.onDialog(dialog -> {
            page.waitForTimeout(100000);
            System.out.println("Dialog message: " + dialog.message());
            dialog.page().click("button:has-text('OK')");  // Accept the alert
            page.waitForTimeout(10000);

          });

          // Navigate to the page with the popup
       //   page.setContent("<button onclick=\"alert('This is an alert!')\">Click Me</button>");

          // Click the button to trigger the alert
      //  	page.locator("button:has-text('OK')").click();

          // Optional wait to see result
          page.waitForTimeout(10000);
          
    //      page.reload();
          
        //  page.pause();
        }
      
    public void clickCheckbox() {

    	page.locator("xpath=//section[text()='Popups']").click();
        page.waitForTimeout(1000);

    	page.locator("//section[text()='Popups']/following::section[text()='Javascript']").click();
        page.waitForTimeout(1000);

    	page.locator(this.checkbox).click();
    	
    	page.onDialog(dialog -> {
    		System.out.println("j");
            System.out.println("Dialog message: " + dialog.message());
            dialog.accept(); // Accept the dialog properly
            page.waitForTimeout(10000); // 
          });

        page.waitForTimeout(2000);

        page.locator("xpath=//button[text()='Delete']").dblclick(new Locator.DblclickOptions().setForce(true));
       
        assertThat(page.locator(this.checkbox)).isAttached();
        
     }
	
    
    public void clickOnFrame() {
    	page.locator("xpath=//ul//li//section[text()='Frames']").click();
        page.waitForTimeout(2000);
        
        page.locator("xpath=//ul//li//section[text()='Frames']//following::section[text()='iframes']").click();
        page.waitForTimeout(2000);

        page.frameLocator("xpath=//span[text()='Write a script to handle frames in web page?']//following::iframe").locator("xpath=//input[@name='username']").fill("PoojaMore");
        
        
    }
    
    public void handleMultiplWindow(BrowserContext context) {
    	page.locator("//ul//li//a//section[text()='Link']").click();
        page.waitForTimeout(5000);
        page.locator("xpath=//ul//li//a[text()='Link in New Tab']").click();
        page.waitForTimeout(2000);
        page.locator("xpath=//ul//li//a[text()='Contact Us']").click();
        page.waitForTimeout(5000);

        List<Page> pages = context.pages();
        
        for (Page page : pages) {
            String title = page.title();
            System.out.println(pages.size());
            System.out.println("Window Title: " + title);

            // Check for a specific title
            if (title.equalsIgnoreCase("Demoapps | Qspider")) {
                System.out.println("Found the desired window!");
                // Do actions on this page
                System.out.println("URL: " + page.url());
                page.waitForTimeout(5000);
                boolean  isDisplayed= page.locator("xpath=//div[@id='root']/div[text()='Contact Us']").isVisible(); // Example action
                page.waitForTimeout(5000);

                
                System.out.println(isDisplayed);
                
                System.out.println("HIIIIIIIIIIIIIIIIIIIIIIIIIIII");
            }
        }
    	
    }
    
    public void handleDropDown() {
        page.waitForTimeout(5000);

    	Locator webele = page.locator("xpath=//ul//li//section[text()='Web Elements']");
    	webele.evaluate("element => element.style.outline = '3px solid lime'");
       // page.waitForTimeout(5000);
    //	webele.click();
        page.waitForTimeout(5000);
      //  page.evaluate("window.scrollBy(0, 3000)");
  //      page.waitForTimeout(5000);
        Locator dropdown = page.locator("xpath=//ul//li//a//section[text()='Dropdown']");
        dropdown.evaluate("element => element.style.outline = '3px solid lime'");
        dropdown.click();
        page.waitForTimeout(5000);
         List<String> dpcountrycode = page.selectOption("xpath=//h3[text()='Phone Number']//following::label[text()='Country Code']//following::select",
        		 new SelectOption().setLabel("+14"));
        ((Locator) dpcountrycode).evaluate("element => element.style.outline = '3px solid lime'");
        ((Locator) dpcountrycode).click();        
        

        
    }
    
}
