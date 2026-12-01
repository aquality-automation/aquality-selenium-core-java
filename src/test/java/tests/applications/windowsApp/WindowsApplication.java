package tests.applications.windowsApp;

import aquality.selenium.core.applications.IApplication;
import io.appium.java_client.remote.AutomationName;
import io.appium.java_client.wincore.WincoreDriver;
import io.appium.java_client.wincore.options.WincoreOptions;
import org.openqa.selenium.WebDriver;

import java.net.URL;
import java.time.Duration;

public class WindowsApplication implements IApplication {
    private long implicitWaitSeconds;
    private final WincoreDriver driver;

    WindowsApplication(long implicitWaitSeconds, String appPath, URL serviceUrl) {
        WincoreOptions options = new WincoreOptions();
        options.setApp(appPath);
        options.setAutomationName(AutomationName.WINCORE);
        driver = new WincoreDriver(serviceUrl, options);
        setImplicitWaitTimeout(Duration.ofSeconds(implicitWaitSeconds));
    }

    @Override
    public WebDriver getDriver() {
        return driver;
    }

    @Override
    public boolean isStarted() {
        return driver.getSessionId() != null;
    }

    @Override
    public void setImplicitWaitTimeout(Duration value) {
        long valueInSeconds = value.getSeconds();
        if (implicitWaitSeconds != valueInSeconds){
            driver.manage().timeouts().implicitlyWait(value);
            implicitWaitSeconds = valueInSeconds;
        }
    }
}
