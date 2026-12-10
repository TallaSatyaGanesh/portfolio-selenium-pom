package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Academic Education section (<section id="education">).
 */
public class EducationPage extends BasePage {

    @FindBy(id = "education")
    private WebElement educationSection;

    @FindBy(xpath = "//section[@id='education']//span[contains(text(),'V. ACADEMIC PEDIGREE')]")
    private WebElement sectionOverline;

    @FindBy(xpath = "//section[@id='education']//h2")
    private WebElement sectionHeading;

    @FindBy(xpath = "//section[@id='education']//div[contains(@class,'md:grid-cols-3')]/div")
    private List<WebElement> educationCards;

    @FindBy(xpath = "//section[@id='education']//h3")
    private List<WebElement> degreeTitles;

    @FindBy(xpath = "//section[@id='education']//span[normalize-space()='CURRENT']")
    private WebElement currentEducationBadge;

    public EducationPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(educationSection);
    }

    public boolean isEducationSectionDisplayed() {
        return isSectionInViewport(educationSection);
    }

    public String getOverlineText() {
        return getText(sectionOverline);
    }

    public String getSectionHeading() {
        return getText(sectionHeading);
    }

    public int getEducationCardCount() {
        scrollToElement(educationSection);
        return waitForAllVisible(educationCards).size();
    }

    public List<String> getDegreeTitles() {
        scrollToElement(educationSection);
        return waitForAllVisible(degreeTitles).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public boolean isCurrentBadgeDisplayed() {
        scrollToElement(currentEducationBadge);
        return isDisplayed(currentEducationBadge);
    }
}
