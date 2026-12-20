package mobile.tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URI;
import java.net.MalformedURLException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void startWikipedia() throws MalformedURLException {
        var options = new UiAutomator2Options();
        options.setUdid(System.getProperty("udid", "emulator-5554"));
        options.setAppPackage("org.wikipedia");
        options.setAppActivity(".main.MainActivity");
        options.setAppWaitActivity("org.wikipedia.*");
        options.setNoReset(true);
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:shouldTerminateApp", true);
        var server = URI.create(System.getProperty("appiumUrl", "http://127.0.0.1:4723"));
        driver = new AndroidDriver(server.toURL(), options);
    }

    @AfterMethod(alwaysRun = true)
    public void stopWikipedia() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
