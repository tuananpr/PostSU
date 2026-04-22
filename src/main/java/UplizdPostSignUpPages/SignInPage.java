package UplizdPostSignUpPages;

import Core.BaseUplizdPages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SignInPage extends BaseUplizdPages {

    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator submitLoginButton;
    private final Locator labelAvatar;

    public SignInPage(Page page) {
        super(page);
        this.emailInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"));
        this.passwordInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
        this.submitLoginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In"));
        this.labelAvatar = page.locator("//div[contains(@class,'avatar')]");
    }

    public void signIn(String userName, String passWord) {
        // First click (Mở popup hoặc focus)
        submitLoginButton.first().click();

        emailInput.fill(userName);
        passwordInput.fill(passWord);
        submitLoginButton.last().click(); // Click nút Sign In để submit
        
        // Assert native: Đợi tối đa 5s để dòng chữ xuất hiện báo hiệu chuyển trang thành công
        assertThat(page.getByText("Build your automation")).isVisible();
    }

    public String label_logoUplizd(String userName) {
        try {
            // Wait up to 5 seconds for the avatar to signify successful login
            labelAvatar.waitFor(new Locator.WaitForOptions().setTimeout(5000));
            System.out.println("SignIn with user " + userName + " successfully");
            return "Logo is displayed";
        } catch (Exception e) {
            // Avatar didn't appear, read the toast message to see why it failed
            String toastMessage = getToastMessage();
            if (toastMessage != null && !toastMessage.trim().isEmpty()) {
                System.out.println("Toast message displayed: " + toastMessage);
                if (toastMessage.contains("Invalid username or password")) {
                    throw new AssertionError("Login fail: Invalid username or password.");
                } else if (toastMessage.contains("User locked out")) {
                    throw new AssertionError("Login fail: User locked out.");
                } else {
                    throw new AssertionError("Message: " + toastMessage);
                }
            }
            throw new AssertionError("Logo is not displayed and no error toast message found.");
        }
    }
}
