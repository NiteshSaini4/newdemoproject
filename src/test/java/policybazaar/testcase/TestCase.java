package policybazaar.testcase;

import org.testng.annotations.Test;

import policybazaar.pageobject.HealthInsuranceAndSelf;

public class TestCase extends BaseClass
{
		@Test
		void healthInsuranceAndSelf() throws Exception
		{
			driver.get(url);
			HealthInsuranceAndSelf healthinsuranceandself=new HealthInsuranceAndSelf(driver);
			healthinsuranceandself.getHealth();
			Thread.sleep(5000);
			healthinsuranceandself.continueHealth();
			
		}
}
