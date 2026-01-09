package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class homePage {

	Page page;

	public homePage(Page page) {
		this.page = page;
	}

	private String loginAd = "//span[@role='presentation']";
	private String ad1 = "//p[@class='sc-jlwm9r-1 ewETUe']";
	private String fareType = "//div[.='Regular']";
	private String fromCity = "//span[text()='From']";
	private String selectFromCity = "input[placeholder='From']";
	private String clickingFromCity = "//span[.='Bengaluru, India']";
	private String ToCity = "//span[text()='To']";
	private String selectToCity = "input[placeholder='To']";
	private String clicikngToCity = "//span[.='New Delhi, India']";
	private String selectingDepartureDate = "//span[text()='Departure']";
	private String clickingOnDepartureDate = "//div[@aria-label='Sat Jan 24 2026']";
	private String selectingReturnDate = "//span[text()='Return']";
	private String clickingOnReturnDate = "//div[@aria-label='Wed Feb 11 2026']";
	private String searchButton = "//a[text()='Search']";

	public void website() {
		page.navigate("https://www.goibibo.com/");
	}

	public void handlingAds() {
		try {
			page.locator(loginAd).click(new Locator.ClickOptions().setTimeout(3000));
		} catch (Exception e) {
		}

		try {
			page.locator(ad1).click(new Locator.ClickOptions().setTimeout(3000));
		} catch (Exception e) {
		}
	}

	public void selectFromCity() {
		page.click(fareType);
		page.locator(fromCity).click();
		page.fill(selectFromCity, "Bengaluru");
		page.locator(clickingFromCity).click();

	}

	public void SelectToCity() {
		page.locator(ToCity).click();
		page.fill(selectToCity, "New Delhi");
		page.click(clicikngToCity);
	}

	public void departureDate() {
		page.click(selectingDepartureDate);
		page.click(clickingOnDepartureDate);

	}

	public void returnDate() {
		page.click(selectingReturnDate);
		page.click(clickingOnReturnDate);
	}

	public void seach() {
		page.click(searchButton);
	}
}
