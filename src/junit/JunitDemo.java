package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.edge.EdgeDriver;

public class JunitDemo {
	
	EdgeDriver driver;



@Before
public void setup()
{
	
	driver=new EdgeDriver();
	driver.get("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/");
}

@Test
public void titleverification()
{
	String acttitle=driver.getTitle();
	String exptitle="TradeHub";
	
	if (acttitle.equals(exptitle))
	{
		System.out.println("Pass"+ exptitle);
	}
	else
	{
		System.out.println("Fail"+ acttitle);
	}
			
	
}

}