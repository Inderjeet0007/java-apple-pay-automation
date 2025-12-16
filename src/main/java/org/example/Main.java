package org.example;

import io.appium.java_client.ios.IOSDriver;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("w3c", true);
        ltOptions.put("deviceName", "iPhone 15");
        ltOptions.put("platformVersion", "17");
        ltOptions.put("platformName", "ios");
        ltOptions.put("isRealMobile", true);
        ltOptions.put("video", true);
        ltOptions.put("visual", true);
        ltOptions.put("network", true);
        ltOptions.put("devicelog", true);
        ltOptions.put("build", "ApplePayAuto");
        ltOptions.put("appium:nativeWebTap", true);
        ltOptions.put("applePay", true);
        ltOptions.put("applePayCardType", new String[] { "discover" });
        capabilities.setCapability("lt:options", ltOptions);
        IOSDriver driver = new IOSDriver(
                new URL("https://<LT_USERNAME>:<LT_ACCESS_KEY>@hub.lambdatest.com/wd/hub"),
                capabilities);
        try {
            driver.get("https://applepaydemo.apple.com/");
            Thread.sleep(5000);
            String pageSource = driver.getPageSource();
            Thread.sleep(3000);
            WebElement ele = driver.findElement(By.id("transcriptButton"));
            ele.getRect();
            int centerX = ele.getRect().x + (ele.getSize().width / 2);
            int centerY = ele.getRect().y + (ele.getSize().height / 2);
            System.out.println("centerX" + centerX);
            System.out.println("centerY" + centerY);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), centerX, centerY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Arrays.asList(tap));

            JSONObject json = new JSONObject();
            json.put("confirmPayment", true);
            ((JavascriptExecutor) driver).executeScript("lambda-applepay", json);
            Thread.sleep(3000);
            new Actions(driver).sendKeys("123456").perform();
            Thread.sleep(3000);
            driver.quit();
        } catch (Exception e) {
            driver.quit();
        }
    }
}