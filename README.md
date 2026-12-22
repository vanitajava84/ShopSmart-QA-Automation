# ShopSmart QA Automation

Automated end-to-end UI test suite for the **ShopSmart** e-commerce web application, built using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**.

---

## Tech Stack
* **Language:** Java
* **Automation Framework:** Selenium WebDriver
* **Test Runner:** TestNG
* **Build & Dependency Management:** Maven (`pom.xml`)
* **Reporting:** ExtentReports
* **Design Pattern:** Page Object Model (POM)

---

## Project Structure

```text
ShopSmart-QA-Automation
├── src
│   ├── main
│   │   └── java
│   │       ├── base
│   │       │   └── BaseTest.java              # WebDriver setup and teardown
│   │       ├── pages
│   │       │   ├── LoginPage.java             # Login page locators and actions
│   │       │   ├── ProductsPage.java          # Product catalog actions
│   │       │   └── CartPage.java              # Shopping cart actions
│   │       └── utils
│   │           └── ExtentReportManager.java   # HTML test report configuration
│   └── test
│       └── java
│           └── tests
│               ├── LoginTest.java             # User authentication test cases
│               ├── ProductsTest.java          # Product browsing & selection tests
│               └── CartTest.java              # Cart & checkout process tests
├── .gitignore



Prerequisites

• Java Development Kit (JDK) 11 or higher
• Apache Maven 3.6+
• Google Chrome (or compatible browser) installed

How to Run the Tests

1. Clone the repository:bash
git clone https://github.com
cd ShopSmart-QA-Automation
Use code with caution.
2. Run tests via Maven:bash
mvn clean test
Use code with caution.
3. Run tests via IntelliJ IDEA:
	• Open the project in IntelliJ IDEA and allow Maven to download dependencies.
	• Right-click on any test class under src/test/java/tests/ (or your testng.xml file) and select Run.

Test Reports

After test execution completes, an interactive HTML execution report is generated automatically via ExtentReportManager in the output/reports directory.

---

### How to Add It to Your GitHub Repo
1. **In IntelliJ IDEA:** Right-click on the root `ShopSmart-QA-Automation` folder in the **Project** panel, select **New > File**, and name it `README.md`.
2. **Paste & save:** Paste the Markdown text above, replace `YOUR-USERNAME` in the clone URL with your GitHub username, and save (`Ctrl + S`).
3. **Commit & push:** Press `Ctrl + K` (uncheck **Amend** if it's still checked), enter `"Add README.md"` as the commit message, and click **Commit and Push...**.
