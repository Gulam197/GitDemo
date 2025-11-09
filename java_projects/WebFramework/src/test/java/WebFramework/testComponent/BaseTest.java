package WebFramework.testComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.json.JsonMapper;

import WebTesting.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest<lp> {
	
	public WebDriver d;
	public LandingPage lp;

	public WebDriver initializeDriver() throws IOException
	{
		String path = System.getProperty("user.dir") + File.separator + 
                "src" + File.separator + "main" + File.separator + 
                "java" + File.separator + "WebFramework" + File.separator + 
                "resources" + File.separator + "GlobalData.properties";


		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(path);
		prop.load(fis);
		String browserName =System.getProperty("browser") != null ? System.getProperty("browser"):prop.getProperty("browser");
//		String browserName = prop.getProperty("browser");
		
		
		if(browserName.contains("chrome"))
		{
//			d.manage().window().setSize(new Dimension(1440, 900));
			ChromeOptions options = new ChromeOptions();	
		    WebDriverManager.chromedriver().setup();
		    if(browserName.contains("chromeheadless"))
		    {
		    options.addArguments("headless");
		    }
		    
            d = new ChromeDriver(options);
            
		
		}
		
		
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			WebDriverManager.firefoxdriver().setup(); // Automatically downloads and sets path
			d = new FirefoxDriver();

		}
		
		
		else if(browserName.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup(); // Handles EdgeDriver setup
		    d = new EdgeDriver();

		}
		
		d.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		
		return d;
		
	}
	
	
	public String takeScreenShot(String testCaseName, WebDriver d) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) d;
		File source = ts.getScreenshotAs(OutputType.FILE);
		
		File file= new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
				
	}
	
	public List<HashMap<String, String>> GetJsonDataToMap(String FilePath) throws IOException
	{
		// read json to String
		String jsonContent = FileUtils.readFileToString(new File(FilePath),
				"UTF-8");
		
		// String to HashMap
		JsonMapper mapper = new JsonMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonContent,
        		new TypeReference<List<HashMap<String, String>>>() {});

		return data;
		
		
	}
	
	    @BeforeMethod(alwaysRun=true)
	    public LandingPage launchApplication() throws IOException
	    {
	    	d=initializeDriver();
	    	lp = new LandingPage(d);		
			lp.goTo();
			return lp;
	    	
	    }
	    
	    @AfterMethod(alwaysRun=true)
	    public void closeBrowse()
	    {
	    	d.close();
	    }
	
	
}
