package pkg;

import org.openqa.selenium.edge.EdgeDriver;

public class FirstScript {

	public static void main(String[] args) {
		
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/");
      /* String acttitle=driver.getTitle();
        String expectedtitle="Tradehub - Supply Chain Excellence";
        
        if (acttitle.equals(expectedtitle))
        	{
        	System.out.println("pass");
        	}
        
        else
        {
        	System.out.println("Fail");
        }
	}*/
		
		String source=driver.getPageSource();
		if(source.contains("Forgot Password?"))
		{
			System.out.println("pass");
		}
		 
		else
	     {
	       System.out.println("Fail");
	     }
	}
}


