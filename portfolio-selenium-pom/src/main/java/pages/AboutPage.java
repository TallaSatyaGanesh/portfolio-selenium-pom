package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the About section (<section id="about">).
 */
public class AboutPage extends BasePage {

    @FindBy(id = "about")
    private WebElement aboutSection;

    @FindBy(xpath = "//section[@id='about']//span[contains(text(),'1.0 // THE ORIGIN')]")
    private WebElement sectionOverline;

    @FindBy(xpath = "//section[@id='about']//h2")
    private WebElement sectionHeading;

    @FindBy(xpath = "//section[@id='about']//img[@alt='Satya Ganesh Talla']")
    private WebElement profileImage;

    @FindBy(xpath = "//section[@id='about']//span[normalize-space()='OPEN TO OPPORTUNITIES']")
    private WebElement openToOpportunitiesBadge;

    @FindBy(xpath = "//section[@id='about']//h3")
    private WebElement fullNameHeading;

    @FindBy(xpath = "//section[@id='about']//h3/following-sibling::p")
    private WebElement bioParagraph;

    @FindBy(xpath = "//section[@id='about']//div[contains(@class,'sm:grid-cols-3')]/div")
    private List<WebElement> statCards;

    public AboutPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(aboutSection);
    }

    public boolean isAboutSectionDisplayed() {
        return isSectionInViewport(aboutSection);
    }

    public String getOverlineText() {
        return getText(sectionOverline);
    }

    public String getSectionHeading() {
        return getText(sectionHeading);
    }

    public boolean isProfileImageDisplayed() {
        scrollToElement(profileImage);
        return isDisplayed(profileImage);
    }

    public boolean isProfileImageLoaded() {
        scrollToElement(profileImage);
        waitForVisibility(profileImage);
        Object complete = executeScriptOnElement(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;",
                profileImage
        );
        return Boolean.TRUE.equals(complete);
    }

    public String getOpenToOpportunitiesText() {
        return getText(openToOpportunitiesBadge);
    }

    public String getFullNameHeading() {
        return getText(fullNameHeading);
    }

    public String getBioText() {
        return getText(bioParagraph);
    }

    public int getStatCardCount() {
        return waitForAllVisible(statCards).size();
    }

    public List<String> getStatCardTexts() {
        return waitForAllVisible(statCards).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }
}
