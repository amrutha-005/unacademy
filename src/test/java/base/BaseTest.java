package base;

import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        playwright = Playwright.create();
        BrowserType.LaunchOptions launch = new BrowserType.LaunchOptions()
                .setHeadless(Config.bool("headless"))
                .setSlowMo(Double.parseDouble(Config.get("slowMo")));
        String b = Config.get("browser").toLowerCase();
        BrowserType type = playwright.chromium();
        if ("chrome".equals(b)) launch.setChannel("chrome");
        else if ("edge".equals(b)) launch.setChannel("msedge");

        browser = type.launch(launch);
        Browser.NewContextOptions options = new Browser.NewContextOptions().setViewportSize(1440, 900);
        String authState = Config.get("authState");
        if (!authState.isBlank() && Files.exists(Paths.get(authState))) {
            options.setStorageStatePath(Paths.get(authState));
        }
        context = browser.newContext(options);
        context.setDefaultTimeout(Config.integer("timeoutMs"));
        page = context.newPage();
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true).setSnapshots(true).setSources(true));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        Path dir = Paths.get("target", "artifacts");
        try { Files.createDirectories(dir); } catch (Exception ignored) {}
        String name = result.getTestClass().getRealClass().getSimpleName() + "_" +
                result.getName().replaceAll("[^a-zA-Z0-9._-]", "_");

        if (page != null && !result.isSuccess()) {
            try {
                page.screenshot(new Page.ScreenshotOptions()
                        .setPath(dir.resolve(name + ".png"))
                        .setFullPage(true));
            } catch (Exception ignored) {}
        }
        if (context != null) {
            try {
                context.tracing().stop(new Tracing.StopOptions()
                        .setPath(dir.resolve(name + ".zip")));
            } catch (Exception ignored) {}
            context.close();
        }
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
