package com.neobank.testcomponents;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.neobank.pageobjects.LoginPage;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class BaseTest {

	public WebDriver driver;
	public LoginPage loginPage;

	public WebDriver initializeDriver() throws IOException, URISyntaxException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\neobank\\resources\\GlobalData.properties");
		prop.load(fis);
		String browserName = System.getProperty("browser")!=null? System.getProperty("browser"):prop.getProperty("browser");
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			if(browserName.contains("chrome"))
			{
				ChromeOptions options=new ChromeOptions();
				if(browserName.contains("headless"))
				{
					options.addArguments("headless");
				}
				options.setPlatformName(prop.getProperty("os"));
				 driver=new RemoteWebDriver(new URI("http://localhost:4444").toURL(),options);		
			}
			else
				if(browserName.contains("edge"))
				{
					EdgeOptions options=new EdgeOptions();
					if(browserName.contains("headless"))
					{
						options.addArguments("headless");
					}
					options.setPlatformName(prop.getProperty("os"));
				 driver=new RemoteWebDriver(new URI("http://localhost:4444/wd/hub").toURL(),options);		
				}
				else
					if(browserName.contains("firefox"))
					{
						FirefoxOptions options=new FirefoxOptions();
						if(browserName.contains("headless"))
						{
							options.addArguments("headless");
						}
						options.setPlatformName(prop.getProperty("os"));
					 driver=new RemoteWebDriver(new URI("http://localhost:4444/wd/hub").toURL(),options);		
					}	
		}
		else 
		if(prop.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			if (browserName.contains("chrome")) 
			{
				ChromeOptions options=new ChromeOptions();
				
				if(browserName.contains("headless"))
				{
					options.addArguments("headless");
				}
				driver = new ChromeDriver(options);
			}   
			else 
				if (browserName.contains("edge"))
			{
					EdgeOptions options=new EdgeOptions();
					if(browserName.contains("headless"))
					{
						options.addArguments("headless");
					}
				driver = new EdgeDriver(options);
			}
			else 
				if (browserName.contains("firefox")) 
			{
					FirefoxOptions options =new FirefoxOptions();
					if(browserName.contains("headless"))
					{
						options.addArguments("headless");
					}
				driver = new FirefoxDriver(options);
			}

	
		}
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}

	
	@BeforeMethod(alwaysRun = true)
	public LoginPage launchApplication() throws IOException, URISyntaxException 
	{
		driver = initializeDriver();
		loginPage = new LoginPage(driver);
		loginPage.goTo();
		return loginPage;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown()
	{
		if (driver != null) 
		{
			driver.quit();
		}
	}

	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException 
	{
		String jsonContent = FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		return data;

	}
	
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png") );
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	}
	@BeforeSuite
	public void startDockerGrid() throws IOException, InterruptedException
	{
		System.out.println("inside @BeforeSuite");
		Process process = Runtime.getRuntime().exec("cmd /c Start_DockerGrid.bat");
       Thread.sleep(12000);
       System.out.println("outside @BeforeSuite");
		// process.waitFor(); 
		/*    
		
		  int retries = 0; 
		  boolean isHubReady = false; 
		  while (!isHubReady && retries <10)
		  {
			  Thread.sleep(2000);
			  URL url = new URL("http://localhost:4444/wd/hub/status");
			  HttpURLConnection conn = (HttpURLConnection) url.openConnection(); 
			  conn.setRequestMethod("GET");
			  isHubReady= conn.getResponseCode() == 200; 
			  retries++;
		  }
		
		
        int retries = 0;
        while (!isHubReady() && retries < 10) {
            Thread.sleep(2000);
            retries++;
        }
        */
        
		 
	}
	
	@AfterSuite
	public void stopDockerGrid() throws IOException, InterruptedException
	{
		Process process = Runtime.getRuntime().exec("cmd /c Stop_DockerGrid.bat");
        process.waitFor();
	}

	public String getRandomString() {
		return RandomStringUtils.randomAlphabetic(6);
	} 

}
