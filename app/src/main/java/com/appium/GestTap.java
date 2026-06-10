package com.appium;

import java.net.URL;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class GestTap {

     public static void main(String[] args)throws Exception  {

     DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("platformName", "Android");
        cap.setCapability("deviceName","emulator-5554");
        cap.setCapability("automationName","UiAutomator2");
        cap.setCapability("app","/Users/shilpakumari/Downloads/ApiDemos-debug.apk");
        
        cap.setCapability("appPackage","io.appium.android.apis");
        cap.setCapability("appActivity","io.appium.android.apis.ApiDemos");


            URL url = new URL("http://127.0.0.1:4723/");

            AndroidDriver driver = new AndroidDriver(url, cap);

             
          driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"+ 
          ".scrollIntoView(new UiSelector().text(\"Views\"))");
          driver.findElement(By.xpath("//android.widget.TextView[@text='Views']")).click();


          driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"+
            ".scrollIntoView(new UiSelector().text(\"Splitting Touches across Views\"))").click();

           WebElement el = driver.findElement(By.xpath("(//android.widget.TextView[@text='Acorn'])[1]"));
            driver.executeScript("mobile: clickGesture",Map.of("elementId", ((RemoteWebElement) el).getId()));

  
            Thread.sleep(4000);
     
                driver.quit();
     }


    
}
