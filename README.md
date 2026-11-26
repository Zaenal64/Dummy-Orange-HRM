<h1 align="center"> 🌐 DummyOrangHRM - Web Automation Testing </h1> 

An automated Web UI testing project for the **OrangeHRM** web application (`https://opensource-demo.orangehrmlive.com/`) built with **Katalon Studio**. 
This project implements **Behavior-Driven Development (BDD)** using Cucumber/Gherkin, a **Page Object Model (POM)** architecture via Custom Keywords, and **Data-Driven Testing (DDT)** integrated with a **MySQL** database.

---

## 🛠️ Tech Stack & Tools

* **Automation Tool:** Katalon Studio (Enterprise / v11.6.0)
* **Programming Language:** Groovy / Java (JavaSE-21)
* **Framework & Methodology:** Cucumber / Gherkin (BDD), Page Object Model (POM), Data-Driven Testing (DDT)
* **Database:** MySQL (`jdbc:mysql://localhost:3306/DummyOrangeOhm`)
* **Version Control:** Git & GitHub
  
---
## 📂 Project Structure
```text
│   .classpath
│   .gitattributes
│   .gitignore
│   .project
│   build.gradle
│   console.properties
│   DummyOrangeHrm.prj
│
├───.cache
│   └───Keywords
│           ..__Include__scripts__groovy__hooks__Hooks
│           ..__Include__scripts__groovy__stepDefinitions__adminAddUserSteps
│           ..__Include__scripts__groovy__stepDefinitions__loginSteps
│           ..__Include__scripts__groovy__stepDefinitions__loginWithDBSteps
│           ..__Include__scripts__groovy__stepDefinitions__logoutSteps
│           ..__Include__scripts__groovy__stepDefinitions__searchSideBarSteps
│           ..__Include__scripts__groovy__stepDefinitions__verifyBreadcrumbsQuickLaunchSteps
│           ..__Test Listeners__Hooks
│           base__BasePage
│           dashboard__Logout
│           dashboard__QuickLaunch
│           dashboard__sideBar
│           login
│           pages__LoginPage
│           pages__TopHeaderLeave
│           page__LoginPage
│           sideBarAdmin__AddUser
│
├───.settings
│       io.cucumber.eclipse.java.prefs
│       org.eclipse.core.resources.prefs
│       org.eclipse.jdt.core.prefs
│       org.eclipse.jdt.groovy.core.prefs
│
├───bin
│   │   .project
│   │
│   ├───groovy
│   │   ├───hooks
│   │   │       Hooks.class
│   │   │
│   │   └───stepDefinitions
│   │           adminAddUserSteps.class
│   │           loginSteps.class
│   │           loginWithDBSteps.class
│   │           logoutSteps.class
│   │           searchSideBarSteps.class
│   │           verifyBreadcrumbsQuickLaunchSteps.class
│   │
│   ├───keyword
│   │   ├───base
│   │   │       BasePage.class
│   │   │
│   │   ├───dashboard
│   │   │       Logout.class
│   │   │       QuickLaunch.class
│   │   │       SideBar.class
│   │   │
│   │   ├───pages
│   │   │       LoginPage.class
│   │   │       TopHeaderLeave.class
│   │   │
│   │   └───sideBarAdmin
│   │           AddUser.class
│   │
│   ├───lib
│   │   │   CustomKeywords.class
│   │   │   S1124_0.class
│   │   │
│   │   └───internal
│   │           GlobalVariable.class
│   │
│   └───listener
├───Checkpoints
├───Data Files
│   └───DB_mySql
│           login_DB.dat
│
├───Drivers
│       mysql-connector-j-26.7.0.jar
│
├───Include
│   ├───config
│   │       log.properties
│   │
│   ├───features
│   │   │   EnterTopHeaderLeave.feature
│   │   │   EnterWithQuickLaunch.feature
│   │   │   Login.feature
│   │   │   LoginWithDB.feature
│   │   │   Logout.feature
│   │   │   SideBarSearch.feature
│   │   │
│   │   └───sideBar
│   │           AdminAddUser.feature
│   │
│   └───scripts
│       └───groovy
│           ├───hooks
│           │       Hooks.groovy
│           │
│           └───stepDefinitions
│                   adminAddUserSteps.groovy
│                   loginSteps.groovy
│                   loginWithDBSteps.groovy
│                   logoutSteps.groovy
│                   searchSideBarSteps.groovy
│                   verifyBreadcrumbsQuickLaunchSteps.groovy
│
├───Keywords
│   ├───base
│   │       BasePage.groovy
│   │
│   ├───dashboard
│   │       Logout.groovy
│   │       QuickLaunch.groovy
│   │       SideBar.groovy
│   │
│   ├───pages
│   │       LoginPage.groovy
│   │       TopHeaderLeave.groovy
│   │
│   └───sideBarAdmin
│           AddUser.groovy
│
├───Libs
│   │   CustomKeywords.groovy
│   │   S1124_0.groovy
│   │
│   └───internal
│           GlobalVariable.groovy
│
├───Object Repository
│   ├───Dashboard
│   │   │   breadcrumbsQuick_txt.rs
│   │   │   breadcrumbs_txt.rs
│   │   │   Logout_btn.rs
│   │   │   profil_img.rs
│   │   │   quickLaunch_txt.rs
│   │   │   titleDashboard_txt.rs
│   │   │
│   │   ├───LeavePage
│   │   │       topHeaderNavbar_txt.rs
│   │   │
│   │   └───SideBar
│   │       │   searchSideBar.rs
│   │       │   sideBar_view.rs
│   │       │
│   │       └───admin_view
│   │               addUser_btn.rs
│   │               AlertSuccessAddUser.rs
│   │               confirmPassword_field.rs
│   │               dropdownStatus.rs
│   │               dropdownUserRole.rs
│   │               employeeName_field.rs
│   │               errorMessagesDynamic_txt.rs
│   │               listStatus.rs
│   │               listUserRole.rs
│   │               password_field.rs
│   │               requiredConfirmPassword_txt.rs
│   │               requiredPassword_txt.rs
│   │               requiredStatus_txt.rs
│   │               requiredUsername_txt.rs
│   │               requiredUserRole_txt.rs
│   │               required_EmployeeName.rs
│   │               saveAddUser_btn.rs
│   │               username_field.rs
│   │
│   └───LoginPage
│           invalidCredentials.rs
│           login_btn.rs
│           password_field.rs
│           requiredPassword_txt.rs
│           requiredUsername_txt.rs
│           titleLogin_txt.rs
│           username_field.rs
│
├───Plugins
├───Profiles
│       default.glbl
│
├───Reports
│   └───Self-healing
│           broken-test-objects-v2.json
│
├───Scripts
│   ├───Auth
│   └───Dashboard
├───settings
│   ├───external
│   │       com.kms.katalon.composer.execution.settings.properties
│   │       com.kms.katalon.core.db.DatabaseSettings.properties
│   │
│   └───internal
│           com.katalon.cucumber.properties
│           com.kms.katalon.composer.project.properties
│           com.kms.katalon.composer.testcase.settings.properties
│           com.kms.katalon.core.webservice.properties
│           com.kms.katalon.execution.properties
│           com.kms.katalon.execution.webservice.properties
│           com.kms.katalon.execution.webui.properties
│           com.kms.katalon.execution.windows.properties
│           com.kms.katalon.integration.qtest.properties
│
├───Test Cases
│   ├───Auth
│   └───Dashboard
├───Test Listeners
└───Test Suites

```

## 🧪 Test Coverage & Scenarios
The automated test scenarios covered in this repository include:

1. Authentication (Login & Logout)
- Standard user login using credentials defined in Global Variables (Login.feature).
- Data-Driven Login fetching credential combinations directly from the LoginOrangeOhm table in a MySQL database (LoginWithDB.feature).
- User session logout (Logout.feature).

2. Admin User Management
- Adding a new user via the Admin module (AdminAddUser.feature).

3. Navigation & Dashboard Interaction
- Filtering menu items through the Sidebar search bar (SideBarSearch.feature).
- Accessing features via the Dashboard Quick Launch widget (EnterWithQuickLaunch.feature).
- Navigating to the Leave module via the Top Header menu (EnterTopHeaderLeave.feature).

## ⚙️ Prerequisites & Configuration
1. Katalon Studio installed on your machine (v11.x or higher recommended with Java 21 support).

2. MySQL Server running locally (localhost:3306) to execute the Data-Driven Testing scenario:
- Create a database named DummyOrangeOhm.
- Create a table named LoginOrangeOhm populated with test credentials (username & password).
- Update the database connection credentials if needed under Data Files > DB_mySql > login_DB.

3. Global Variables (Profiles/default.glbl):
- baseUrl: https://opensource-demo.orangehrmlive.com/
- username: admin
- password: admin123


## 🚀 How to Run the Project
1. Clone this repository:

Bash
git clone [https://github.com/your-username/DummyOrangeHrm.git](https://github.com/your-username/DummyOrangeHrm.git)

2. Open the project in Katalon Studio:
- Go to File > Open Project and select the DummyOrangeHrm directory.

3. Select the Execution Profile:
- Ensure the active profile in the top-right corner is set to default.

4. Execute the Tests:
- Single Test Case: Open the Test Cases folder, select a test case, and click Run (choose your preferred browser such as Chrome or Edge).
- Test Suite: Open the Test Suites folder, select the suite, and click Run to execute the entire test suite and generate reports in the Reports/ folder.
