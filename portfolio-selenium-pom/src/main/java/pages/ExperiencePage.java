package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Experience / Internships section (<section id="experience">).
 */
public class ExperiencePage extends BasePage {

    @FindBy(id = "experience")
    private WebElement experienceSection;

    @FindBy(xpath = "//section[@id='experience']//span[contains(text(),'III. WORK EXPERIENCE')]")
    private WebElement sectionOverline;

    @FindBy(xpath = "//section[@id='experience']//h2")
    private WebElement sectionHeading;

    @FindBy(xpath = "//section[@id='experience']//div[contains(@class,'md:grid-cols-3')]/div")
    private List<WebElement> internshipCards;

    @FindBy(xpath = "//section[@id='experience']//h3")
    private List<WebElement> internshipRoleTitles;

    @FindBy(xpath = "//section[@id='experience']//h3/following-sibling::p[1]")
    private List<WebElement> internshipCompanies;

    public ExperiencePage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(experienceSection);
    }

    public boolean isExperienceSectionDisplayed() {
        return isSectionInViewport(experienceSection);
    }

    public String getOverlineText() {
        return getText(sectionOverline);
    }

    public String getSectionHeading() {
        return getText(sectionHeading);
    }

    public int getInternshipCardCount() {
        scrollToElement(experienceSection);
        return waitForAllVisible(internshipCards).size();
    }

    public List<String> getInternshipRoleTitles() {
        scrollToElement(experienceSection);
        return waitForAllVisible(internshipRoleTitles).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public List<String> getInternshipCompanies() {
        scrollToElement(experienceSection);
        return waitForAllVisible(internshipCompanies).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }
}
