# Selenium POM Framework (Java 25, TestNG, Maven)

A Maven-based Selenium WebDriver Page Object Model (POM) test automation project in Eclipse IDE on Windows, targeting the login flow on `https://the-internet.herokuapp.com/login`.

## Versions & Tooling Used

| Component | Version / Details | Path / Notes |
| --- | --- | --- |
| **Java JDK** | JDK 25 (`release 25`) | `C:\Program Files\Java\jdk-25` |
| **Eclipse IDE** | Eclipse IDE for Java Developers (TestNG plugin optional for CLI runs) | Workspace: `D:\eclipse-workspace\selenium-pom-framework` |
| **Apache Maven** | Maven 3.x (e.g., `3.10.3` binary ZIP) | Configured via `MAVEN_HOME` and `%MAVEN_HOME%\bin` in Windows `Path` |
| **Selenium Java** | `4.55.0` | Declared in `pom.xml` |
| **TestNG** | `7.12.0` | Declared in `pom.xml` (without `<scope>test</scope>` when `BaseTest` is under `src/main/java`) |
| **Maven Surefire** | `3.5.2` | Configured to execute `testng.xml` |
| **Maven Compiler** | Configured with `release 25` | Matches JDK 25 |

## Official Downloads & Setup Links

- **Oracle JDK 25 / Java Downloads:** https://www.oracle.com/java/technologies/downloads/
- **Eclipse IDE Downloads:** https://www.eclipse.org/downloads/
- **Apache Maven Downloads:** https://maven.apache.org/download.cgi
- **TestNG for Eclipse (Update Site):** https://testng.org/testng-eclipse-update-site
- **Target Test Page:** https://the-internet.herokuapp.com/login

## Project Structure

```text
selenium-pom-framework/
├── pom.xml
├── testng.xml
├── .gitignore
├── README.md
└── src/
    ├── main/java/com/automation/
    │   ├── base/
    │   │   └── BaseTest.java
    │   └── pages/
    │       └── LoginPage.java
    └── test/java/com/automation/tests/
        └── LoginTest.java
```

## Environment Setup on Windows

### 1. Install Java 25 (JDK)
1. Download and install **JDK 25** from Oracle's downloads page.
2. Confirm it is installed at `C:\Program Files\Java\jdk-25`.
3. Set `JAVA_HOME` to `C:\Program Files\Java\jdk-25` and add `%JAVA_HOME%\bin` to Windows **Path**.

### 2. Install Eclipse IDE
1. Download **Eclipse IDE** from https://www.eclipse.org/downloads/ and install it.
2. Open workspace `D:\eclipse-workspace\selenium-pom-framework`.
3. Verify the project's **JRE System Library** and Maven compiler settings point to **Java 25**.
4. *(Optional)* Install **TestNG for Eclipse** via **Help -> Eclipse Marketplace...** or **Help -> Install New Software...** using `https://testng.org/testng-eclipse-update-site` if you want **Run As -> TestNG Suite** on `testng.xml`.

### 3. Install Apache Maven CLI
1. Download the binary ZIP archive from https://maven.apache.org/download.cgi (for example, `apache-maven-3.10.3-bin.zip`).
2. Extract it to a folder such as `C:\Program Files\Apache\maven` (containing `bin\mvn.cmd`).
3. Open **Environment Variables** (`sysdm.cpl`), set `MAVEN_HOME` to `C:\Program Files\Apache\maven`, and add `%MAVEN_HOME%\bin` to **Path**.
4. Restart PowerShell and verify:

```powershell
mvn -v
```

## Key Framework Details & Troubleshooting Notes

- **`BaseTest.java` (`protected WebDriver driver;`):** Declare `protected WebDriver driver;` at class scope and initialize `driver = new ChromeDriver();` in `@BeforeMethod setUp()`. Quit in `@AfterMethod(alwaysRun = true) tearDown()`.
- **Avoid Shadowing `driver` in `LoginTest.java`:** Do **not** declare a separate `WebDriver driver;` field inside `LoginTest`; let it inherit `BaseTest.driver` so `new LoginPage(driver)` does not receive `null`.
- **Package Consistency:** Keep `BaseTest`, `LoginPage`, and `LoginTest` package declarations and imports aligned (for example, `com.automation.base`, `com.automation.pages`, `com.automation.tests`) with no stale duplicate classes.

## Running the Test Suite

```powershell
cd D:\eclipse-workspace\selenium-pom-framework
mvn -e clean test
```

Surefire reports are generated under `target\surefire-reports`.

## `.gitignore` & Pushing to GitHub

```powershell
cd D:\eclipse-workspace\selenium-pom-framework

@"
target/
.classpath
.project
.settings/
.DS_Store
Thumbs.db
*.log
"@ | Out-File -FilePath .gitignore -Encoding utf8

git init
git branch -M main
git add .
git commit -m "Add Selenium TestNG POM framework"
git remote add origin https://github.com/googlepriya/selenium-pom-framework.git
git push -u origin main
```

If `git push` returns `Repository not found`, confirm the repository exists under the signed-in GitHub account (`googlepriya`), check `git remote -v`, and clear stale Windows Credential Manager entries for `git:https://github.com` if needed.
## Switching From JDK 1.8 (Java 8) to JDK 25

1. **Windows Environment Variables:** Update `JAVA_HOME` to `C:\Program Files\Java\jdk-25` and ensure `%JAVA_HOME%\bin` precedes any Java 8 path in `Path`. Reopen PowerShell and verify with `java -version` and `mvn -v`.
2. **Eclipse Installed JREs:** Go to **Window -> Preferences -> Java -> Installed JREs**, add `C:\Program Files\Java\jdk-25` as a **Standard VM**, and select it under **Project -> Properties -> Java Build Path -> Libraries**.
3. **Eclipse Compiler Level:** Under **Project -> Properties -> Java Compiler**, match the compliance level to **25**.
4. **Maven (`pom.xml`):** Use `<maven.compiler.release>25</maven.compiler.release>` and `<release>25</release>` in `maven-compiler-plugin` instead of `1.8`, then run **Alt+F5** (**Maven -> Update Project...**) and `mvn -e clean test`.
