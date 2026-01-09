package pages;

import java.nio.file.Paths;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ChoosingFlightPage {

	Page page;
	private String popup = "//button[text()='OKAY, GOT IT!']";
	private String bookButton = "//button[normalize-space()='Book Now']";

	public ChoosingFlightPage(Page page) {
		this.page = page;
	}

	public void handlingPopUp() {
		try {
			if (page.locator(popup).isVisible()) {
				page.click(popup);
			}
		} catch (Exception e) {
			// ignore 
		}
	}

	public void scrollTillEnd() {
		int previousHeight = 0;

		while (true) {
			int currentHeight = ((Number) page.evaluate("document.body.scrollHeight")).intValue();

			if (currentHeight == previousHeight)
				break;

			previousHeight = currentHeight;
			page.mouse().wheel(0, 3000);
			page.waitForTimeout(1000);
		}
	}

//	public void selectingFlight() {
//
//		page.click(bookButton);
//		page.screenshot(new Page.ScreenshotOptions()
//				.setPath(Paths.get("src/test/resources/screenshots/bookingDetails.png")));
//	}
	public void selectingFlight() {

		page.waitForSelector(bookButton);

	    boolean isBookNowVisible = page.locator(bookButton).isVisible();

	    Assert.assertTrue(
	        isBookNowVisible,
	        "Book Now button is not visible"
	    );
	    page.click(bookButton);

	    page.screenshot(new Page.ScreenshotOptions()
	            .setPath(Paths.get("src/test/resources/screenshots/bookingDetails.png")));
	}

}
