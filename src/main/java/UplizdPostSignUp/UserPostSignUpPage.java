package UplizdPostSignUp;

import Core.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class UserPostSignUpPage extends BasePage {

    // Locators do Codegen sinh ra
    private final Locator sendOnlyButton;
    private final Locator signInLink;
    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator submitLoginButton;

    public UserPostSignUpPage(Page page) {
        super(page);
        this.sendOnlyButton = page.locator("section")
                .filter(new Locator.FilterOptions().setHasText("Send only · No inbox")).getByRole(AriaRole.BUTTON);
        this.signInLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sign in"));
        this.emailInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"));
        this.passwordInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
        this.submitLoginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In"));
    }

    // Actions
    public void goToSignInPopup() {
        sendOnlyButton.click();
        signInLink.click();
    }

    public void login(String username, String password) {
        emailInput.click();
        emailInput.fill(username);
        // Bỏ qua các lệnh ấn phím Tab dưa thừa của quá trình ghi record
        // Điền Pass và Click Submit
        passwordInput.click();
        passwordInput.fill(password);
        submitLoginButton.click();
    }
}
