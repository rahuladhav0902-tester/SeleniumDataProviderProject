package dataprovider;

import org.testng.annotations.DataProvider;

public class TestData {

	@DataProvider(name = "loginData", parallel = true)
	public Object[][] getLoginData() {
	    return new Object[][] {
	        {"kpc4plz876@xkxkud.com", "kpc4plz876@xkxkud.comM2"},
	        {"rioplay8@zudpck.com", "rioplay8@zudpck.comM2"},
	        {"kajetij360@jeanssi.com", "kajetij360@jeanssi.comM2"}
	    };
	}
}
