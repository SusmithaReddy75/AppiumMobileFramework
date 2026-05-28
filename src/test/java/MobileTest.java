import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import io.appium.java_client.android.Activity;
import java.net.URL;

public class MobileTest {

    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("emulator-5554");
        options.setAppPackage("com.android.settings");
        options.setAppActivity(".Settings");
        options.setNoReset(true);

        // Create driver ONLY ONCE
        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void verifySettingsOpens() throws InterruptedException {

        // Open Settings app
        driver.startActivity(new Activity("com.android.settings", ".Settings"));

        // Wait 3 seconds
        Thread.sleep(3000);

        // Get current activity
        String activity = driver.currentActivity();

        System.out.println("Current Activity: " + activity);

        Assert.assertNotNull(activity, "Settings app did not open!");

        System.out.println("✅ Settings app opened successfully!!");
    }

    @AfterMethod
    public void teardown() {

        if (driver != null) {

            // Close Settings app
            driver.terminateApp("com.android.settings");

            // End Appium session
            driver.quit();

            System.out.println("✅ Settings app closed successfully");
        }
    }
}