# Portfolio Selenium POM Test Suite

Automated UI test suite built with **Java 17+**, **Selenium WebDriver 4**, **Page Factory (POM)**, and **TestNG** for [Satya Ganesh Talla's Portfolio](https://talla-satya-ganesh.vercel.app).

## Project Structure

```text
portfolio-selenium-pom/
├── pom.xml
├── testng.xml
└── src/
    ├── main/java/
    │   ├── base/
    │   │   └── BasePage.java
    │   └── pages/
    │       ├── NavbarPage.java
    │       ├── HomePage.java
    │       ├── AboutPage.java
    │       ├── SkillsPage.java
    │       ├── ExperiencePage.java
    │       ├── ProjectsPage.java
    │       ├── EducationPage.java
    │       ├── CertificationsPage.java
    │       ├── ContactPage.java
    │       └── FooterPage.java
    └── test/java/
        ├── base/
        │   └── BaseTest.java
        └── tests/
            └── PortfolioTest.java
```

## Running in IntelliJ IDEA

1. Extract `portfolio-selenium-pom.zip`.
2. Open **IntelliJ IDEA** -> **File -> Open...** and select `portfolio-selenium-pom/pom.xml` (open as Maven project).
3. Wait for Maven dependencies (`selenium-java` and `testng`) to download.
4. Ensure Project SDK is set to **Java 17** or newer.
5. Right-click `testng.xml` (or `PortfolioTest.java`) and select **Run**.

## Running via Maven CLI

```bash
mvn clean test
```

To test against the local Vite dev server (`http://localhost:5173`):
- Either edit `BASE_URL` in `src/test/java/base/BaseTest.java`, or pass:
```bash
mvn clean test -DbaseUrl=http://localhost:5173
```
