package com.appium;

import java.net.URL;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.android.AndroidDriver;

public class PinchZoominout {
    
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


          driver.findElementByAndroidUIAutomator( "new UiScrollable(new UiSelector().scrollable(true))" + 
          ".scrollIntoView(new UiSelector().text(\"WebView\"))");


           driver.findElementByAccessibilityId("WebView").click();

          // WebElement webpage = driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"WebView\"]"));
            WebElement webView = driver.findElement(By.className("android.webkit.WebView"));
           
            //zoomin
            driver.executeScript("mobile: pinchOpenGesture",Map.of( "elementId", ((RemoteWebElement) webView).getId(),"percent", 
            0.8,
            "speed", 300 ));

            //zoomout
            driver.executeScript("mobile: pinchCloseGesture",Map.of("elementId", ((RemoteWebElement)webView).getId(), "percent",
             0.8,"speed", 300));


             driver.terminateApp("io.appium.android.apis");

      }
    
}
