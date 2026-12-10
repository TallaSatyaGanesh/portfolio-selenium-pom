package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the fixed header and floating pill navigation bar (<header>).
 */
public class NavbarPage extends BasePage {

    @FindBy(xpath = "//header//button[contains(., 'Satya Ganesh')]")
    private WebElement brandLogoButton;

    @FindBy(xpath = "//header//nav")
    private WebElement desktopNav;

    @FindBy(xpath = "//header//nav//button")
    private List<WebElement> desktopNavButtons;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Home']")
    private WebElement homeNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='About']")
    private WebElement aboutNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Expertise']")
    private WebElement expertiseNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Experience']")
    private WebElement experienceNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Projects']")
    private WebElement projectsNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Education']")
    private WebElement educationNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Certifications']")
    private WebElement certificationsNavButton;

    @FindBy(xpath = "//header//nav//button[normalize-space()='Contact']")
    private WebElement contactNavButton;

    @FindBy(xpath = "//header//button[normalize-space()='Resume']")
    private WebElement resumeButton;

    @FindBy(css = "header button[aria-label='Toggle menu']")
    private WebElement mobileMenuToggleButton;

    public NavbarPage(WebDriver driver) {
        super(driver);
    }

    public boolean isBrandLogoDisplayed() {
        return isDisplayed(brandLogoButton);
    }

    public String getBrandLogoText() {
        return getText(brandLogoButton);
    }

    public void clickBrandLogo() {
        clickFixed(brandLogoButton);
    }

    public boolean isDesktopNavDisplayed() {
        return isDisplayed(desktopNav);
    }

    public int getDesktopNavLinkCount() {
        return waitForAllVisible(desktopNavButtons).size();
    }

    public List<String> getDesktopNavLabels() {
        return waitForAllVisible(desktopNavButtons).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public void clickHome() {
        clickFixed(homeNavButton);
    }

    public void clickAbout() {
        clickFixed(aboutNavButton);
    }

    public void clickExpertise() {
        clickFixed(expertiseNavButton);
    }

    public void clickExperience() {
        clickFixed(experienceNavButton);
    }

    public void clickProjects() {
        clickFixed(projectsNavButton);
    }

    public void clickEducation() {
        clickFixed(educationNavButton);
    }

    public void clickCertifications() {
        clickFixed(certificationsNavButton);
    }

    public void clickContact() {
        clickFixed(contactNavButton);
    }

    public boolean isResumeButtonDisplayed() {
        return isDisplayed(resumeButton);
    }

    public String getResumeButtonText() {
        return getText(resumeButton);
    }

    public void clickResumeButton() {
        clickFixed(resumeButton);
    }

    public boolean isMobileMenuToggleDisplayed() {
        return mobileMenuToggleButton.isDisplayed();
    }

    public void toggleMobileMenu() {
        clickFixed(mobileMenuToggleButton);
    }
}
