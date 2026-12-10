package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Contact & Live Interaction Form section (<section id="contact">).
 */
public class ContactPage extends BasePage {

    @FindBy(id = "contact")
    private WebElement contactSection;

    @FindBy(xpath = "//section[@id='contact']//span[contains(text(),'// LIVE INTERACTION MODE')]")
    private WebElement sectionOverline;

    @FindBy(xpath = "//section[@id='contact']//h2")
    private WebElement sectionHeading;

    @FindBy(xpath = "//section[@id='contact']//span[contains(text(),'payload_preview.json')]")
    private WebElement payloadPreviewHeader;

    @FindBy(xpath = "//section[@id='contact']//span[contains(.,'LIVE_STREAM')]")
    private WebElement liveStreamBadge;

    @FindBy(xpath = "//section[@id='contact']//span[contains(text(),'sender:')]/following-sibling::span")
    private WebElement previewSenderValue;

    @FindBy(xpath = "//section[@id='contact']//span[contains(text(),'email:')]/following-sibling::span")
    private WebElement previewEmailValue;

    @FindBy(xpath = "//section[@id='contact']//span[contains(text(),'message:')]/following-sibling::span")
    private WebElement previewMessageValue;

    @FindBy(xpath = "//section[@id='contact']//span[contains(text(),'destination:')]/following-sibling::span")
    private WebElement previewDestinationValue;

    @FindBy(xpath = "//section[@id='contact']//button[.//span[normalize-space()='Copy Email'] or .//span[normalize-space()='Copied!']]")
    private WebElement copyEmailButton;

    @FindBy(css = "#contact form")
    private WebElement contactForm;

    @FindBy(css = "#contact input[name='firstName']")
    private WebElement firstNameInput;

    @FindBy(css = "#contact input[name='lastName']")
    private WebElement lastNameInput;

    @FindBy(css = "#contact input[name='email']")
    private WebElement emailInput;

    @FindBy(css = "#contact textarea[name='message']")
    private WebElement messageTextarea;

    @FindBy(css = "#contact form button[type='submit']")
    private WebElement sendMessageButton;

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(contactSection);
    }

    public boolean isContactSectionDisplayed() {
        return isSectionInViewport(contactSection);
    }

    public String getOverlineText() {
        return getText(sectionOverline);
    }

    public String getSectionHeading() {
        return getText(sectionHeading);
    }

    public boolean isPayloadPreviewDisplayed() {
        scrollToElement(payloadPreviewHeader);
        return isDisplayed(payloadPreviewHeader) && isDisplayed(liveStreamBadge);
    }

    public String getPreviewSender() {
        return getText(previewSenderValue);
    }

    public String getPreviewEmail() {
        return getText(previewEmailValue);
    }

    public String getPreviewMessage() {
        return getText(previewMessageValue);
    }

    public String getPreviewDestination() {
        return getText(previewDestinationValue);
    }

    public void clickCopyEmail() {
        click(copyEmailButton);
    }

    public String getCopyButtonText() {
        return getText(copyEmailButton);
    }

    public boolean isFormDisplayed() {
        scrollToElement(contactForm);
        return isDisplayed(contactForm);
    }

    public void enterFirstName(String firstName) {
        sendKeys(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        sendKeys(lastNameInput, lastName);
    }

    public void enterEmail(String email) {
        sendKeys(emailInput, email);
    }

    public void enterMessage(String message) {
        sendKeys(messageTextarea, message);
    }

    public void fillContactForm(String firstName, String lastName, String email, String message) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterMessage(message);
    }

    public void clickSendMessage() {
        click(sendMessageButton);
    }

    public String getSendButtonText() {
        return getText(sendMessageButton);
    }

    public boolean isEmailFieldValid() {
        scrollToElement(emailInput);
        Object valid = executeScriptOnElement("return arguments[0].checkValidity();", emailInput);
        return Boolean.TRUE.equals(valid);
    }

    public boolean isMessageFieldValid() {
        scrollToElement(messageTextarea);
        Object valid = executeScriptOnElement("return arguments[0].checkValidity();", messageTextarea);
        return Boolean.TRUE.equals(valid);
    }

    public String getFirstNameValue() {
        return getAttribute(firstNameInput, "value");
    }

    public String getLastNameValue() {
        return getAttribute(lastNameInput, "value");
    }

    public String getEmailValue() {
        return getAttribute(emailInput, "value");
    }

    public String getMessageValue() {
        return getAttribute(messageTextarea, "value");
    }
}
