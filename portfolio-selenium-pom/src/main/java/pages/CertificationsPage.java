package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Verified Industry Certifications sub-section (<div id="certifications">).
 */
public class CertificationsPage extends BasePage {

    @FindBy(id = "certifications")
    private WebElement certificationsSection;

    @FindBy(xpath = "//div[@id='certifications']/p[contains(text(),'Verified Industry Certifications')]")
    private WebElement sectionHeading;

    @FindBy(xpath = "//div[@id='certifications']//div[contains(@class,'lg:grid-cols-3')]/div")
    private List<WebElement> certificationCards;

    @FindBy(xpath = "//div[@id='certifications']//div[contains(@class,'lg:grid-cols-3')]/div//p[contains(@class,'font-display')]")
    private List<WebElement> certificationTitles;

    public CertificationsPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(certificationsSection);
    }

    public boolean isCertificationsSectionDisplayed() {
        return isSectionInViewport(certificationsSection);
    }

    public String getSectionHeading() {
        return getText(sectionHeading);
    }

    public int getCertificationCardCount() {
        scrollToElement(certificationsSection);
        return waitForAllVisible(certificationCards).size();
    }

    public List<String> getCertificationTitles() {
        scrollToElement(certificationsSection);
        return waitForAllVisible(certificationTitles).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }
}
