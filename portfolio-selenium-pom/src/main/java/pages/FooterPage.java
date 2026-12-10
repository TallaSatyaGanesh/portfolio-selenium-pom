package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Footer section (<footer>).
 */
public class FooterPage extends BasePage {

    @FindBy(tagName = "footer")
    private WebElement footerSection;

    @FindBy(xpath = "//footer//h2")
    private WebElement footerHeroName;

    @FindBy(xpath = "//footer//button[normalize-space()='(View More)']")
    private WebElement viewMoreButton;

    @FindBy(css = "footer a[href^='mailto:']")
    private WebElement directEmailLink;

    @FindBy(xpath = "//footer//a[normalize-space()='GitHub']")
    private WebElement githubLink;

    @FindBy(xpath = "//footer//a[normalize-space()='LinkedIn']")
    private WebElement linkedinLink;

    @FindBy(xpath = "//footer//a[normalize-space()='HackerRank']")
    private WebElement hackerrankLink;

    @FindBy(xpath = "//footer//span[contains(text(),'© 2026')]")
    private WebElement copyrightText;

    @FindBy(xpath = "//footer//button[contains(.,'Top')]")
    private WebElement backToTopButton;

    public FooterPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(footerSection);
    }

    public boolean isFooterDisplayed() {
        return isSectionInViewport(footerSection);
    }

    public String getFooterHeroName() {
        return getText(footerHeroName);
    }

    public void clickViewMore() {
        click(viewMoreButton);
    }

    public String getDirectEmailHref() {
        return getAttribute(directEmailLink, "href");
    }

    public String getDirectEmailText() {
        return getText(directEmailLink);
    }

    public String getGitHubHref() {
        return getAttribute(githubLink, "href");
    }

    public String getLinkedInHref() {
        return getAttribute(linkedinLink, "href");
    }

    public String getHackerRankHref() {
        return getAttribute(hackerrankLink, "href");
    }

    public String getCopyrightText() {
        return getText(copyrightText);
    }

    public void clickBackToTop() {
        click(backToTopButton);
    }
}
