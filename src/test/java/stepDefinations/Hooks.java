package stepDefinations;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks extends BaseClass {
	
	@Before
	public void setup() throws IOException
	{
		
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(file);
	
		logger= LogManager.getLogger(this.getClass());  //log4j2
		
		
		
		String browser = p.getProperty("browser").toLowerCase();

	    if (browser.equals("chrome")) {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	    }
	     else if (browser.equals("edge")) 
	     {
	    	 WebDriverManager.edgedriver()
	            .avoidBrowserDetection()
	            .forceDownload()
	            .setup();
	         driver = new EdgeDriver();
	     }
	     else if (browser.equals("firefox")) {
	        WebDriverManager.firefoxdriver().setup();
	        driver = new FirefoxDriver();
	    }

		driver.manage().window().maximize();
		
		
	}

    
	
	@After
    public void tearDown(Scenario scenario) throws IOException {

        if (scenario.isFailed()) {

            String screenshotName = scenario.getName().replaceAll(" ", "_");

            // save screenshot to folder
            captureScreen(screenshotName);

            // attach screenshot to cucumber report
            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", screenshotName);
        }

        if (driver != null) {
            driver.quit();
        }
    }
}
