package com.appium;

import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;

public class MyDemoapp {

    public static void main(String[] args) throws Exception  {

        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("platformName", "Android");
        cap.setCapability("deviceName","emulator-5554");
        cap.setCapability("automationName","UiAutomator2");
        cap.setCapability("app","/Users/shilpakumari/Downloads/mda-2.2.0-25.apk");

        cap.setCapability("appPackage","com.saucelabs.mydemoapp.android");
        cap.setCapability("appActivity","com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        URL url = new URL("http://127.0.0.1:4723/");


         AndroidDriver driver = new AndroidDriver(url, cap);

         driver.findElementById("android:id/button1").click();
          
         driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" +

          ".scrollIntoView(new UiSelector()" +".resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\"))").click();
 
           Thread.sleep(4000);

             driver.quit();




        

    }
    
}
