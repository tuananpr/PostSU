package UplizdPostSignUp.Pages;

import Core.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SampleLoginPage extends BasePage {

    // Locators
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;

    public SampleLoginPage(Page page) {
        super(page);
        this.usernameInput = page.locator("input[name='username']");
        this.passwordInput = page.locator("input[name='password']");
        this.loginButton = page.locator("button[type='submit']");
    }

    // Actions
    public void login(String username, String password) {
        usernameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();
    }
}
