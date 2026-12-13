# Portfolio UI Test Automation — Selenium Java (POM + TestNG)

An automated end-to-end UI testing framework built with **Selenium WebDriver (Java 17)**, **Page Object Model (POM)** with **Page Factory**, and **TestNG** to validate the live portfolio website **[talla-satya-ganesh.vercel.app](https://talla-satya-ganesh.vercel.app)**.

---

## Key Features
- **Strict Page Object Model (POM):** Clean separation between UI locators/actions (`src/main/java/pages`) and test assertions (`src/test/java/tests`).
- **Reusable Base Architecture:** Centralized explicit waits (`WebDriverWait`), smooth scrolling, focus management, and intercepted-click handling inside `BasePage.java`.
- **Single-Session Sequential Walkthrough:** Executes end-to-end UI verification across all 8 sections (`Home`, `About`, `Expertise`, `Experience`, `Projects`, `Education`, `Certifications`, and `Contact`) in a single continuous browser session.
- **Zero Driver Management Overhead:** Powered by Selenium Manager for automatic ChromeDriver resolution.

------

## Tech Stack
| Component | Technology |
| :--- | :--- |  
| **Language** | Java 17 |
| **Automation Engine** | Selenium WebDriver 4.39.0 |
| **Design Pattern** | Page Object Model (POM) + Page Factory |
| **Test Framework** | TestNG 7.10.2 |
| **Build & Dependency Tool** | Apache Maven |

---

## Project Structure
```text
portfolio-selenium-pom/
├── pom.xml                                  # Maven dependencies & Surefire TestNG config
├── testng.xml                               # TestNG suite runner configuration
├── README.md                                # Project documentation
└── src/
    ├── main/java/
    │   ├── base/
    │   │   └── BasePage.java                # Explicit waits, click helpers & scroll utilities
    │   └── pages/                           # Assertion-free Page Object classes
    │       ├── NavbarPage.java              # Header navigation links & Resume CTA
    │       ├── HomePage.java                # Hero section & 3 interactive timeline tabs
    │       ├── AboutPage.java               # Profile portrait, status badge & bio stats
    │       ├── SkillsPage.java              # Dual marquee rows & 5 skill category cards
    │       ├── ExperiencePage.java          # Career trajectory & 3 internship cards
    │       ├── ProjectsPage.java            # 6 project cards, badges & GitHub links
    │       ├── EducationPage.java           # Academic timeline & CURRENT status badge
    │       ├── CertificationsPage.java      # 6 verified industry certification cards
    │       ├── ContactPage.java             # Contact form inputs, Copy Email & JSON preview
    │       └── FooterPage.java              # Social links, direct mailto & Back-to-Top button
    └── test/java/
        ├── base/
        │   └── BaseTest.java                # ChromeDriver lifecycle (@BeforeClass / @AfterClass)
        └── tests/
            └── PortfolioTest.java           # End-to-end sequential UI test suite
