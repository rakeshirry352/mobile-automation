package utilities;
package utilities;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import javax.imageio.ImageIO;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import ru.yandex.qatools.ashot.shooting.ShootingStrategy;

public class MobileTestUtility {

    private MobileTestUtility() {
        // Prevent instantiation
    }

    /**
     * Start the Appium server programmatically.
     * @param appiumJsPath Path to the Appium main.js file.
     * @param ipAddress IP Address for the server.
     * @param port Port number for the server.
     * @param timeout Timeout duration in seconds.
     * @return Started AppiumDriverLocalService instance.
     */
    public static AppiumDriverLocalService startAppiumServer(String appiumJsPath, String ipAddress, int port, int timeout) {
        AppiumDriverLocalService service = new AppiumServiceBuilder()
                .withAppiumJS(new File(appiumJsPath))
                .withIPAddress(ipAddress)
                .usingPort(port)
                .withTimeout(Duration.ofSeconds(timeout))
                .build();
        service.start();
        System.out.println("Appium server started at: " + service.getUrl());
        return service;
    }

    /**
     * Stop the Appium server.
     * @param service AppiumDriverLocalService instance.
     */
    public static void stopAppiumServer(AppiumDriverLocalService service) {
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("Appium server stopped.");
        }
    }

    /**
     * Initialize an AndroidDriver.
     * @param serviceUrl URL of the running Appium server.
     * @param deviceName Name of the device.
     * @param appPath Path to the app's APK file.
     * @return AndroidDriver instance.
     * @throws URISyntaxException If the service URL is invalid.
     */
    public static AndroidDriver initializeAndroidDriver(String serviceUrl, String deviceName, String appPath) throws URISyntaxException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(deviceName);
        options.setApp(appPath);
        AndroidDriver driver = new AndroidDriver(new URI(serviceUrl).toURL(), options);
        System.out.println("AndroidDriver initialized successfully.");
        return driver;
    }

    /**
     * Capture a screenshot of the current screen and save it as a file.
     * @param driver AppiumDriver instance.
     * @return Path to the saved screenshot.
     * @throws Exception If an error occurs during file operations.
     */
    public static String captureScreenshot(AppiumDriver driver) throws Exception {
        SimpleDateFormat sf = new SimpleDateFormat("dd-MMM-yyyy-hh-mm-ss-SSS");
        Date dt = new Date();
        String filePath = System.getProperty("user.dir") + "\\target\\" + sf.format(dt) + ".png";
        File src = driver.getScreenshotAs(OutputType.FILE);
        File dest = new File(filePath);
        FileHandler.copy(src, dest);
        System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
        return dest.getAbsolutePath();
    }

    /**
     * Capture a full-page screenshot using AShot and save it as a file.
     * @param driver AppiumDriver instance.
     * @return Path to the saved full-page screenshot.
     * @throws Exception If an error occurs during file operations.
     */
    public static String captureFullPageScreenshot(AppiumDriver driver) throws Exception {
        SimpleDateFormat sf = new SimpleDateFormat("dd-MMM-yyyy-hh-mm-ss-SSS");
        Date dt = new Date();
        String filePath = System.getProperty("user.dir") + "\\target\\" + sf.format(dt) + ".png";
        File dest = new File(filePath);
        AShot ashot = new AShot();
        ShootingStrategy shootingStrategy = ShootingStrategies.viewportPasting(1000);
        Screenshot screenshot = ashot.shootingStrategy(shootingStrategy).takeScreenshot(driver);
        ImageIO.write(screenshot.getImage(), "PNG", dest);
        System.out.println("Full-page screenshot saved at: " + dest.getAbsolutePath());
        return dest.getAbsolutePath();
    }
}


