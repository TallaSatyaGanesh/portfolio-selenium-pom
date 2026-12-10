package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Hero section (<section id="hero">).
 */
public class HomePage extends BasePage {

    @FindBy(id = "hero")
    private WebElement heroSection;

    @FindBy(xpath = "//section[@id='hero']//div[contains(@class,'max-w-2xl')]//button")
    private List<WebElement> timelineTabButtons;

    @FindBy(xpath = "//section[@id='hero']//button[.//span[normalize-space()='CREATIVE DEVELOPER']]")
    private WebElement creativeDeveloperTab;

    @FindBy(xpath = "//section[@id='hero']//button[.//span[normalize-space()='AI & MACHINE LEARNING']]")
    private WebElement aiMachineLearningTab;

    @FindBy(xpath = "//section[@id='hero']//button[.//span[normalize-space()='SCALABLE SYSTEMS']]")
    private WebElement scalableSystemsTab;

    @FindBy(xpath = "//section[@id='hero']//p[contains(text(), \"HI, I'M SATYA GANESH\")]")
    private WebElement preHeadingText;

    @FindBy(xpath = "//section[@id='hero']//h1")
    private WebElement heroHeading;

    @FindBy(xpath = "//section[@id='hero']//h1/span[1]")
    private WebElement heroHeadingMain;

    @FindBy(xpath = "//section[@id='hero']//h1/span[2]")
    private WebElement heroHeadingSub;

    @FindBy(xpath = "//section[@id='hero']//div[contains(@class,'space-y-5')]/div[1]")
    private WebElement specTag;

    @FindBy(xpath = "//section[@id='hero']//div[contains(@class,'space-y-5')]/p")
    private WebElement specDescription;

    @FindBy(xpath = "//section[@id='hero']//div[contains(@class,'space-y-5')]//div[contains(@class,'flex-wrap')]/span")
    private List<WebElement> focusAreaBadges;

    @FindBy(xpath = "//section[@id='hero']//button[normalize-space()='See My Work']")
    private WebElement seeMyWorkButton;

    @FindBy(xpath = "//section[@id='hero']//button[normalize-space()='Contact Me']")
    private WebElement contactMeButton;

    @FindBy(xpath = "//section[@id='hero']//button[contains(., 'SCROLL TO SCRUB TIMELINE')]")
    private WebElement scrollToScrubButton;

    @FindBy(xpath = "//section[@id='hero']//span[normalize-space()='ANDHRA PRADESH, INDIA']")
    private WebElement locationLabel;

    @FindBy(xpath = "//section[@id='hero']//span[normalize-space()='B.TECH CSE 2023-2027']")
    private WebElement degreeLabel;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeroSectionDisplayed() {
        return isDisplayed(heroSection);
    }

    public int getTimelineTabCount() {
        return waitForAllVisible(timelineTabButtons).size();
    }

    public void selectCreativeDeveloperTab() {
        click(creativeDeveloperTab);
        waitForTextPresent(heroHeadingMain, "CREATIVE");
    }

    public void selectAiMachineLearningTab() {
        click(aiMachineLearningTab);
        waitForTextPresent(heroHeadingMain, "AI & MACHINE");
    }

    public void selectScalableSystemsTab() {
        click(scalableSystemsTab);
        waitForTextPresent(heroHeadingMain, "SCALABLE");
    }

    public String getPreHeadingText() {
        return getText(preHeadingText);
    }

    public String getHeroHeadingMainText() {
        return getText(heroHeadingMain);
    }

    public String getHeroHeadingSubText() {
        return getText(heroHeadingSub);
    }

    public String getSpecTagText() {
        return getText(specTag);
    }

    public String getSpecDescriptionText() {
        return getText(specDescription);
    }

    public List<String> getFocusAreaBadges() {
        return waitForAllVisible(focusAreaBadges).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public boolean isSeeMyWorkButtonDisplayed() {
        return isDisplayed(seeMyWorkButton);
    }

    public void clickSeeMyWork() {
        click(seeMyWorkButton);
    }

    public boolean isContactMeButtonDisplayed() {
        return isDisplayed(contactMeButton);
    }

    public void clickContactMe() {
        click(contactMeButton);
    }

    public void clickScrollToScrubTimeline() {
        click(scrollToScrubButton);
    }

    public String getLocationLabelText() {
        return getText(locationLabel);
    }

    public String getDegreeLabelText() {
        return getText(degreeLabel);
    }
}
