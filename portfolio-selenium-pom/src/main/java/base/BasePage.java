package base;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base Page Object containing PageFactory initialization and reusable
 * WebDriverWait helper methods shared across all portfolio page classes.
 */
public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    /**
     * Waits until the specified element is visible in the DOM and viewport.
     */
    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits until all elements in the provided list are visible.
     */
    protected List<WebElement> waitForAllVisible(List<WebElement> elements) {
        return wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    /**
     * Waits until the specified element is visible and enabled for clicking.
     */
    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits for an element to become clickable, scrolls it to the center of the
     * viewport (avoiding overlap with the fixed header), clicks it, and blurs focus.
     */
    protected void click(WebElement element) {
        scrollToElement(element);
        WebElement clickable = waitForClickable(element);
        try {
            clickable.click();
        } catch (ElementClickInterceptedException ex) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);
        }
        clearFocus(clickable);
    }

    /**
     * Clicks a fixed-position element (such as navbar items) without scrolling it,
     * and blurs focus so no persistent focus ring remains on other nav items.
     */
    protected void clickFixed(WebElement element) {
        WebElement clickable = waitForClickable(element);
        try {
            clickable.click();
        } catch (ElementClickInterceptedException ex) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);
        }
        clearFocus(clickable);
    }

    /**
     * Removes browser focus outline from clicked elements and activeElement.
     */
    protected void clearFocus(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "if (arguments[0]) arguments[0].blur();" +
                            "if (document.activeElement) document.activeElement.blur();",
                    element
            );
        } catch (Exception ignored) {
        }
    }

    /**
     * Waits for an element to be visible, clears existing content, and types text.
     */
    protected void sendKeys(WebElement element, String text) {
        scrollToElement(element);
        WebElement visible = waitForVisibility(element);
        visible.clear();
        visible.sendKeys(text);
    }

    /**
     * Waits for visibility and returns the trimmed text content of an element.
     */
    protected String getText(WebElement element) {
        return waitForVisibility(element).getText().trim();
    }

    /**
     * Waits for visibility and returns the value of the requested HTML attribute.
     */
    protected String getAttribute(WebElement element, String attribute) {
        return waitForVisibility(element).getAttribute(attribute);
    }

    /**
     * Safely checks whether an element becomes visible within the explicit wait window.
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            return waitForVisibility(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Waits until the element contains the expected text substring.
     */
    protected boolean waitForTextPresent(WebElement element, String expectedText) {
        return wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
    }

    /**
     * Scrolls the specified element into the vertical center of the viewport
     * so fixed headers do not obscure interactions.
     */
    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});",
                element
        );
    }

    /**
     * Checks whether a section element is scrolled into or near the viewport.
     */
    protected boolean isSectionInViewport(WebElement section) {
        scrollToElement(section);
        return isDisplayed(section);
    }

    /**
     * Evaluates a DOM property or custom JS expression on an element.
     */
    protected Object executeScriptOnElement(String script, WebElement element) {
        return ((JavascriptExecutor) driver).executeScript(script, element);
    }
}