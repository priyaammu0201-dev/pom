package baseTest;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;


public class BaseClass {
    
    public static WebDriver driver;
    public Logger logger;
    public Properties p;

@BeforeClass(groups={"Regression","Master"})
 
@Parameters({"os", "browser"})
    public void setup(@Optional("windows") String os, @Optional("chrome") String br) throws IOException{
         //loading config properties file
        FileReader file = new FileReader("./src//test//resources//config.properties");
         p = new Properties();
         p.load(file);
         //log4j2
        logger = LogManager.getLogger(this.getClass());
         
            if(p.getProperty("execution_env").equalsIgnoreCase("remote")){
            DesiredCapabilities cap = new DesiredCapabilities(); //Desired capabilities is a class
            //OS
            if(os.equalsIgnoreCase("windows")){
            cap.setPlatform(Platform.WIN11);
         }
         else if(os.equalsIgnoreCase("linux")){
            cap.setPlatform(Platform.LINUX);
         }
            else if (os.equalsIgnoreCase("mac")) {
                  cap.setPlatform(Platform.MAC);
}
         else{
            System.out.println("No matching os");
            return;
         }
        
        
         //browser
         switch (br.toLowerCase()) {
            case "chrome": cap.setBrowserName("chrome");
            break;
            case "edge": cap.setBrowserName("edge");
         break;
         case "firefox": cap.setBrowserName("firefox");
         break;
         
            default: System.out.println("no matching browser");
                return;
         }
         driver = new RemoteWebDriver(new URL("http://192.168.1.36:4444"),cap);
        }
         if(p.getProperty("execution_env").equalsIgnoreCase("local"))
        {
            switch(br.toLowerCase()) {

        case "chrome": driver=new ChromeDriver();
        break;
        case "edge": driver = new EdgeDriver();
        break;
        case "firefox": driver = new FirefoxDriver();
        break;
        default: throw new IllegalArgumentException("Unsupported browser: " + br);
       
    }
        }
        /* p = new Properties();
        try (InputStream file = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (file == null) {
                throw new FileNotFoundException("config.properties not found on the test classpath");
            }
            p.load(file);
        } */

       
        //String browser = br == null ? "" : br.trim().toLowerCase(Locale.ROOT);
       /*  switch (browser) {

        case "chrome": driver=new ChromeDriver();
        break;
        case "edge": driver = new EdgeDriver();
        break;
        default: throw new IllegalArgumentException("Unsupported browser: " + br);
    } */

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        String url = p.getProperty("url");
        if (url == null || url.isBlank()) {
            throw new IllegalStateException("Missing required property 'url' in config.properties");
        }
        driver.get(url);
        driver.manage().window().maximize();

        }
   @AfterClass 
         public void tearDown(){
            if (driver != null) {
                driver.quit();
            }
    }
    

     public String randomeString(){
        String genString = RandomStringUtils.randomAlphabetic(5);
        return genString;
    } 
    public String randomeNumber(){
        String genNum = RandomStringUtils.randomNumeric(4);
        return genNum;

    }
    public String randomeAlphaNumber(){
    String genString = RandomStringUtils.randomAlphabetic(5);
    String genNum = RandomStringUtils.randomNumeric(4);
return(genString+genNum);
    }
    public String captureScreenshot(String tname) throws IOException{

        if (!(driver instanceof TakesScreenshot screenshot)) {
            throw new IllegalStateException("Screenshot unavailable because the WebDriver is not initialized or does not support screenshots");
        }

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        File targetDirectory = new File(System.getProperty("user.dir"), "screenshots");
        Files.createDirectories(targetDirectory.toPath());
        File targetFile = new File(targetDirectory, tname + "_" + timeStamp + ".png");
        Files.copy(screenshot.getScreenshotAs(OutputType.FILE).toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        return targetFile.getAbsolutePath();
       
    }
}



    

