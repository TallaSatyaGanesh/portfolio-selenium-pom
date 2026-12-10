package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Featured Engineering Projects section (<section id="projects">).
 */
public class ProjectsPage extends BasePage {

    @FindBy(id = "projects")
    private WebElement projectsSection;

    @FindBy(xpath = "//section[@id='projects']//span[contains(text(),'IV. PORTFOLIO WORK')]")
    private WebElement sectionOverline;

    @FindBy(xpath = "//section[@id='projects']//h2")
    private WebElement sectionHeading;

    @FindBy(xpath = "//section[@id='projects']//h2/following-sibling::p")
    private WebElement sectionSubtitle;

    @FindBy(xpath = "//section[@id='projects']//div[contains(@class,'lg:grid-cols-3')]/div")
    private List<WebElement> projectCards;

    @FindBy(xpath = "//section[@id='projects']//h3")
    private List<WebElement> projectTitles;

    @FindBy(xpath = "//section[@id='projects']//img")
    private List<WebElement> projectImages;

    @FindBy(xpath = "//section[@id='projects']//a[contains(@href,'github.com')]")
    private List<WebElement> githubCodeLinks;

    @FindBy(xpath = "//section[@id='projects']//span[contains(text(),'[ ACADEMIC ]')]")
    private List<WebElement> academicOnlyLabels;

    @FindBy(xpath = "//section[@id='projects']//span[normalize-space()='Ongoing']")
    private WebElement ongoingStatusBadge;

    public ProjectsPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToSection() {
        scrollToElement(projectsSection);
    }

    public boolean isProjectsSectionDisplayed() {
        return isSectionInViewport(projectsSection);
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

    public int getProjectCardCount() {
        scrollToElement(projectsSection);
        return waitForAllVisible(projectCards).size();
    }

    public List<String> getProjectTitles() {
        scrollToElement(projectsSection);
        return waitForAllVisible(projectTitles).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public int getProjectImageCount() {
        scrollToElement(projectsSection);
        return waitForAllVisible(projectImages).size();
    }

    public int getGitHubCodeLinkCount() {
        scrollToElement(projectsSection);
        return waitForAllVisible(githubCodeLinks).size();
    }

    public List<String> getGitHubCodeUrls() {
        scrollToElement(projectsSection);
        return waitForAllVisible(githubCodeLinks).stream()
                .map(el -> el.getAttribute("href"))
                .collect(Collectors.toList());
    }

    public int getAcademicLabelCount() {
        scrollToElement(projectsSection);
        return waitForAllVisible(academicOnlyLabels).size();
    }

    public boolean isOngoingBadgeDisplayed() {
        scrollToElement(ongoingStatusBadge);
        return isDisplayed(ongoingStatusBadge);
    }

    public void clickGitHubCodeLinkByIndex(int index) {
        List<WebElement> links = waitForAllVisible(githubCodeLinks);
        click(links.get(index));
    }
}
