package base;

import java.util.Arrays;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTest {
	protected Playwright play;
	protected Browser br;
	protected BrowserContext context;
	protected Page pg;

	@BeforeMethod
	public void setUp() {
		play = Playwright.create();
		br = play.chromium()
				.launch(new BrowserType.LaunchOptions()
						.setHeadless(false)
						.setArgs(Arrays.asList("--start-maximized")));
		context=br.newContext(new Browser.NewContextOptions()
				.setViewportSize(null));
		pg = context.newPage();
	}

	@AfterMethod
	public void teardown() {
		br.close();
		play.close();
	}
}
