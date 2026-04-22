package Core;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class BaseUplizdPages extends BasePage {

    // Locators
    private final Locator loading;
    private final Locator labelThundraSnackBarError;
    private final Locator labelToolTip;
    private final Locator labelToastContainer;

    public BaseUplizdPages(Page page) {
        super(page);
        this.loading = page.locator("//div[@class='loading-container']");
        this.labelThundraSnackBarError = page.locator("//snack-bar-container[contains(.,'Error')]");
        this.labelToolTip = page.locator("//div[@class='tooltip BR']");
        this.labelToastContainer = page.locator("//div[@matsnackbarlabel]");
    }

    public void waitForLoadingComplete() {
        if (loading.isVisible()) {
            loading.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        }
    }

    public boolean isLoadingDisplays(){
        return loading.isVisible();
    }

    public boolean isThundraErrorDisplay() {
        return labelThundraSnackBarError.isVisible();
    }

    public void closeToolTip() {
        waitForLoadingComplete();
        int counter = 0;
        int attempts = 3;
        while (counter < attempts) {
            if (labelToolTip.isVisible()) {
                labelToolTip.click();
                labelToolTip.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
                counter++;
            } else {
                break;
            }
        }
    }

    public String getToastMessage() {
        // Playwright auto-waits before retrieving text content
        labelToastContainer.waitFor();
        return labelToastContainer.textContent();
    }
}
