package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ChoosingFlightPage;
import pages.homePage;

public class goibiboTest extends BaseTest {
	@Test
	public void flightBooking() {
		homePage hp = new homePage(pg);
		hp.website();
		hp.handlingAds();
		pg.waitForLoadState();
		hp.selectFromCity();
		hp.SelectToCity();
		hp.departureDate();
		hp.returnDate();
		hp.seach();
		pg.waitForLoadState();
		
		//flight Selection
		ChoosingFlightPage cf = new ChoosingFlightPage(pg);
		cf.handlingPopUp();
		cf.scrollTillEnd();
		cf.selectingFlight();
		pg.waitForLoadState();
		
	}

}
