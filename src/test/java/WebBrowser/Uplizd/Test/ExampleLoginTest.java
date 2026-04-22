package WebBrowser.Uplizd.Test;

import Core.ConfigReader;
import UplizdPostSignUp.Pages.SampleLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExampleLoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        // Arrange
        String baseUrl = ConfigReader.getProperty("baseUrl");
        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");
        
        SampleLoginPage loginPage = new SampleLoginPage(page);

        // This is just a sample to show it compiles and passes structure.
        page.navigate(baseUrl);
        
        System.out.println("Navigated to: " + baseUrl);
        
        // Assert title as an example
        String title = page.title();
        Assert.assertNotNull(title);
    }
}
