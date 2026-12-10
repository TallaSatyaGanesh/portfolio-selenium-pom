package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Skills / Expertise section (<section id="skills">).
 */
public class SkillsPage extends BasePage {

    @FindBy(id = "skills")
    private WebElement skillsSection;

    @FindBy(xpath = "//section[@id='skills']//span[contains(text(),'II. TECHNICAL STACK')]")
    private WebElement sectionOverline;

    @FindBy(xpath = "//section[@id='skills']//h2")
    private WebElement sectionHeading;

    @FindBy(xpath = "//section[@id='skills']//h2/following-sibling::p")
    private WebElement sectionSubtitle;

    @FindBy(css = "#skills .animate-marquee > div")
    private List<WebElement> marqueeRow1Badges;

    @FindBy(css = "#skills .animate-marquee-reverse > div")
    private List<WebElement> marqueeRow2Badges;

    @FindBy(xpath = "//section[@id='skills']//div[contains(@class,'lg:grid-cols-3')]/div")
    private List<WebElement> skillCategoryCards;

    @FindBy(xpath = "//section[@id='skills']//h3")
    private List<WebElement> skillCategoryHeadings;

    public SkillsPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(skillsSection);
    }

    public boolean isSkillsSectionDisplayed() {
        return isSectionInViewport(skillsSection);
    }

    public String getOverlineText() {
        return getText(sectionOverline);
    }

    public String getSectionHeading() {
        return getText(sectionHeading);
    }

    public String getSectionSubtitle() {
        return getText(sectionSubtitle);
    }

    public int getMarqueeRow1Count() {
        scrollToElement(skillsSection);
        return marqueeRow1Badges.size();
    }

    public int getMarqueeRow2Count() {
        scrollToElement(skillsSection);
        return marqueeRow2Badges.size();
    }

    public int getSkillCategoryCardCount() {
        scrollToElement(skillsSection);
        return waitForAllVisible(skillCategoryCards).size();
    }

    public List<String> getSkillCategoryNames() {
        scrollToElement(skillsSection);
        return waitForAllVisible(skillCategoryHeadings).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }
}
