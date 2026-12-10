package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AboutPage;
import pages.CertificationsPage;
import pages.ContactPage;
import pages.EducationPage;
import pages.ExperiencePage;
import pages.FooterPage;
import pages.HomePage;
import pages.NavbarPage;
import pages.ProjectsPage;
import pages.SkillsPage;

/**
 * Sequential visual walkthrough & end-to-end POM test suite for Satya Ganesh Talla's Portfolio.
 */
public class PortfolioTest extends BaseTest {

    @Test(priority = 1, description = "1. Home page & 3 sub-tabs walkthrough")
    public void step1_HomeSectionAndSubTabs() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isHeroSectionDisplayed(), "Home section should be visible.");
        demoPause(1200);

        // 1st Sub-tab: CREATIVE DEVELOPER
        homePage.selectCreativeDeveloperTab();
        Assert.assertEquals(homePage.getHeroHeadingMainText(), "CREATIVE");
        demoPause(1200);

        // 2nd Sub-tab: AI & MACHINE LEARNING
        homePage.selectAiMachineLearningTab();
        Assert.assertEquals(homePage.getHeroHeadingMainText(), "AI & MACHINE");
        demoPause(1200);

        // 3rd Sub-tab: SCALABLE SYSTEMS
        homePage.selectScalableSystemsTab();
        Assert.assertEquals(homePage.getHeroHeadingMainText(), "SCALABLE");
        demoPause(1200);

        // Back to 1st tab
        homePage.selectCreativeDeveloperTab();
        demoPause(800);
    }

    @Test(priority = 2, description = "2. Click About button and view complete About section")
    public void step2_AboutSection() {
        NavbarPage navbarPage = new NavbarPage(driver);
        AboutPage aboutPage = new AboutPage(driver);

        navbarPage.clickAbout();
        demoPause(1000);
        Assert.assertTrue(aboutPage.isAboutSectionDisplayed(), "About section should be visible.");
        smoothScrollSection("#about");
    }

    @Test(priority = 3, description = "3. Click Expertise button and view complete Skills section")
    public void step3_ExpertiseSection() {
        NavbarPage navbarPage = new NavbarPage(driver);
        SkillsPage skillsPage = new SkillsPage(driver);

        navbarPage.clickExpertise();
        demoPause(1000);
        Assert.assertTrue(skillsPage.isSkillsSectionDisplayed(), "Expertise/Skills section should be visible.");
        smoothScrollSection("#skills");
    }

    @Test(priority = 4, description = "4. Click Experience button and view complete Experience section")
    public void step4_ExperienceSection() {
        NavbarPage navbarPage = new NavbarPage(driver);
        ExperiencePage experiencePage = new ExperiencePage(driver);

        navbarPage.clickExperience();
        demoPause(1000);
        Assert.assertTrue(experiencePage.isExperienceSectionDisplayed(), "Experience section should be visible.");
        smoothScrollSection("#experience");
    }

    @Test(priority = 5, description = "5. Click Projects button and view all 6 Project cards")
    public void step5_ProjectsSection() {
        NavbarPage navbarPage = new NavbarPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);

        navbarPage.clickProjects();
        demoPause(1000);
        Assert.assertTrue(projectsPage.isProjectsSectionDisplayed(), "Projects section should be visible.");
        Assert.assertEquals(projectsPage.getProjectCardCount(), 6);
        smoothScrollSection("#projects");
    }

    @Test(priority = 6, description = "6. Click Education button and view complete Education section")
    public void step6_EducationSection() {
        NavbarPage navbarPage = new NavbarPage(driver);
        EducationPage educationPage = new EducationPage(driver);

        navbarPage.clickEducation();
        demoPause(1000);
        Assert.assertTrue(educationPage.isEducationSectionDisplayed(), "Education section should be visible.");
        smoothScrollSection("#education");
    }

    @Test(priority = 7, description = "7. Click Certifications button and view all Certifications")
    public void step7_CertificationsSection() {
        NavbarPage navbarPage = new NavbarPage(driver);
        CertificationsPage certificationsPage = new CertificationsPage(driver);

        navbarPage.clickCertifications();
        demoPause(1000);
        Assert.assertTrue(certificationsPage.isCertificationsSectionDisplayed(), "Certifications section should be visible.");
        Assert.assertEquals(certificationsPage.getCertificationCardCount(), 6);
        smoothScrollSection("#certifications");
    }

    @Test(priority = 8, description = "8. Click Contact button and automatically fill details")
    public void step8_ContactSectionAndAutoFill() {
        NavbarPage navbarPage = new NavbarPage(driver);
        ContactPage contactPage = new ContactPage(driver);
        FooterPage footerPage = new FooterPage(driver);

        navbarPage.clickContact();
        demoPause(1000);
        Assert.assertTrue(contactPage.isContactSectionDisplayed(), "Contact section should be visible.");

        // Automatically fill Contact Form details
        contactPage.fillContactForm(
                "Satya Ganesh",
                "Talla",
                "tallaganesh17@gmail.com",
                "Automated POM Walkthrough: All portfolio sections verified successfully!"
        );
        demoPause(1200);

        Assert.assertEquals(contactPage.getFirstNameValue(), "Satya Ganesh");
        Assert.assertEquals(contactPage.getLastNameValue(), "Talla");
        Assert.assertEquals(contactPage.getEmailValue(), "tallaganesh17@gmail.com");

        // Copy Email & verify live JSON preview
        contactPage.clickCopyEmail();
        Assert.assertEquals(contactPage.getCopyButtonText(), "Copied!");
        demoPause(1200);

        // Scroll slightly down to show Footer before closing
        smoothScrollSection("footer");
        Assert.assertTrue(footerPage.isFooterDisplayed(), "Footer should be visible.");
        demoPause(1500);
    }

    /**
     * Smoothly scrolls through a section from top to bottom so every card/detail is visible on screen.
     */
    private void smoothScrollSection(String cssSelector) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement section = driver.findElement(By.cssSelector(cssSelector));
            long top = ((Number) js.executeScript(
                    "return window.scrollY + arguments[0].getBoundingClientRect().top - 80;", section)).longValue();
            long height = ((Number) js.executeScript("return arguments[0].offsetHeight;", section)).longValue();

            int steps = 4;
            long stepSize = Math.max(height / steps, 120);
            for (int i = 1; i <= steps; i++) {
                long targetY = top + (stepSize * i);
                js.executeScript("window.scrollTo({top: arguments[0], behavior: 'smooth'});", targetY);
                demoPause(650);
            }
        } catch (Exception ignored) {
        }
    }

    private void demoPause(long millis) {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "if (document.activeElement) document.activeElement.blur();"
            );
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}