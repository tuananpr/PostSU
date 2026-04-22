package WebBrowser.UplizdPostSignUp.Test;

import Core.ConfigReader;
import UplizdPostSignUpPages.SignInPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignInTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        // 1. Import data from Config
        String baseUrl = ConfigReader.getProperty("baseUrl");
        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");

        // 2. Open website
        page.navigate(baseUrl);

        // 3. Initialize SignInPage and perform action
        SignInPage signInPage = new SignInPage(page);

        // 4. Call Sign in function
        signInPage.signIn(username, password);

        // Assert native: Wait up to 5s for the text to appear, indicating successful
        // login
        assertThat(page.getByText("Build your automation")).isVisible();
        System.out.println("SignIn with user " + username + " successfully");
    }
}
