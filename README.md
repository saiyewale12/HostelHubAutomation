# HostelHub Automation Framework

Positive end-to-end UI test automation framework for **HostelHub**, built with:

- **Java 21**
- **Selenium WebDriver 4.29.0** (Selenium Manager handles browser drivers automatically)
- **TestNG 7.11.0**
- **Apache Maven**
- **Allure Report 2.29.1** (with AspectJ weaver + `allure-maven` plugin — works with or without global Allure CLI)
- **SLF4J + Logback** structured logging

All XPath locators in the Page Objects were derived directly (read-only) from the HostelHub React frontend (`d:\Development\hostelhub\frontend\src`). No files in `hostelhub` were modified.

---

## Project Structure

```text
hostelhub_Automation/
├── pom.xml                                  # Maven build, Surefire, AspectJ & Allure plugin config
├── testng.xml                               # Full positive automation suite
├── testng-smoke.xml                         # Fast smoke subset (group = "smoke")
├── src/
│   ├── main/java/com/hostelhub/automation/
│   │   ├── config/ConfigReader.java         # System property / env var / properties reader
│   │   ├── driver/DriverManager.java        # ThreadLocal WebDriver factory (Chrome/Edge/Firefox)
│   │   ├── utils/
│   │   │   ├── ElementActions.java          # Allure @Step wrappers + CustomSelect helper
│   │   │   ├── WaitUtils.java               # Explicit WebDriverWait helpers
│   │   │   ├── ScreenshotUtils.java         # Allure screenshot & diagnostic attachments
│   │   │   └── TestDataGenerator.java       # Unique emails, mobiles, room numbers & dates
│   │   └── pages/
│   │       ├── BasePage.java
│   │       ├── components/                  # Navbar, DashboardSidebar, EnquiryModal
│   │       ├── auth/                        # LoginPage, SignUpPage, AdminLoginPage
│   │       ├── publicpages/                 # Home, Hostels, HostelDetails, AvailableRooms, RoomDetails, About, Features
│   │       ├── student/                     # StudentDashboard, StudentEnquiries, StudentAdmissions
│   │       ├── owner/                       # OwnerDashboard, OwnerRooms, OwnerEnquiries, OwnerOccupants, OwnerWardens, OwnerProperty
│   │       └── admin/                       # AdminDashboard, AdminRooms, AdminOwnerApplications, AdminUsers, AdminBanners, AdminReviews
│   └── test/
│       ├── java/com/hostelhub/automation/
│       │   ├── base/BaseTest.java           # WebDriver lifecycle & role login helpers
│       │   ├── listeners/
│       │   │   ├── AllureTestListener.java  # Screenshots, URL attachment, environment.properties & categories.json
│       │   │   └── RetryAnalyzer.java       # Configurable retry handler
│       │   └── tests/
│       │       ├── PublicDiscoveryTest.java
│       │       ├── AuthenticationPositiveTest.java
│       │       ├── StudentRegistrationPositiveTest.java
│       │       ├── StudentJourneyPositiveTest.java
│       │       ├── OwnerWorkflowPositiveTest.java
│       │       └── SuperAdminPortalPositiveTest.java
│       └── resources/
│           ├── config.properties            # Default URLs, browser, timeouts & dev demo creds
│           ├── allure.properties            # Allure output directory
│           ├── categories.json              # Allure defect categorization
│           └── logback-test.xml             # Console + rolling file logging
```

---

## Prerequisites

1. **Java 21+** and **Maven 3.9+** installed and on `PATH`.
2. **Chrome**, **Edge**, or **Firefox** installed.
3. **Target Environment**: Defaults to the hosted deployment at `https://hostelhub-flax-eight.vercel.app` (override with `-DbaseUrl=...` for local `http://localhost:5173`).

---

## Running Tests

### Run Full Positive Suite
```powershell
mvn clean test
```

### Run Smoke Suite Only
```powershell
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

### Run in Headless Mode or Different Browser
```powershell
mvn clean test -Dbrowser=chrome -Dheadless=true
mvn clean test -Dbrowser=edge -Dheadless=false
```

### Override Target URL or Enable Write Tests
```powershell
mvn clean test -DbaseUrl=http://localhost:5173 -DenableWriteTests=true
```

### Accounts & Credentials (No Seeded Users Required)

The hosted HostelHub environment has no seeded demo accounts:

- **Super Admin / Admin**: configured in `src/test/resources/config.properties` as `superadmin@gmail.com` and `admin@gmail.com`. Supply their passwords via `-DsuperadminPassword=...` / `-DadminPassword=...` or env vars (`HOSTELHUB_SUPERADMIN_PASSWORD`, `HOSTELHUB_ADMIN_PASSWORD`), or inside `config.properties`.
- **Student**: automatically created via the real `/signup` UI procedure (no seeded user needed) and reused across the test run via `TestAccountStore`.
- **Owner**: automatically onboarded via the 3-step `/signup?role=owner` UI (including a real generated PDF KYC upload) and approved by Super Admin on `/superadmin/owner-applications` when `superadminPassword` is provided.
- **Warden**: automatically appointed by the approved Owner via `/owner/wardens` UI.

Override any account via `-D` flags or environment variables:
- `HOSTELHUB_SUPERADMIN_EMAIL` / `HOSTELHUB_SUPERADMIN_PASSWORD`
- `HOSTELHUB_ADMIN_EMAIL` / `HOSTELHUB_ADMIN_PASSWORD`
- `HOSTELHUB_OWNER_EMAIL` / `HOSTELHUB_OWNER_PASSWORD`
- `HOSTELHUB_WARDEN_EMAIL` / `HOSTELHUB_WARDEN_PASSWORD`
- `HOSTELHUB_STUDENT_EMAIL` / `HOSTELHUB_STUDENT_PASSWORD`

---

### Render & Vercel Pacing / Warm-Up Settings

Because the hosted deployment runs on Vercel + Render, the framework applies configurable delays and a one-time backend warm-up ping on suite start (`src/test/resources/config.properties`):

- `timeout.explicit=45`, `timeout.page.load=60`, `timeout.script=30`
- `delay.action.ms=600` (after clicks, typing, dropdown selection)
- `delay.navigation.ms=1200` (after opening routes and queue refreshes)
- `delay.between.tests.ms=1500` (cool-down between test methods)
- `render.warmup.enabled=true` (pings Vercel + `/api/discovery/hostels` once before the first test)
- `retry.max.count=1`

Override any value at runtime:
```powershell
mvn clean test "-DdelayActionMs=900" "-DdelayNavigationMs=2000" "-DdelayBetweenTestsMs=2000"
```

---

## Allure Reporting

Allure results are written to `target/allure-results` (with automatic screenshots on failure, environment info, and defect categories).

### Generate Static HTML Report
```powershell
mvn allure:report
```
Open `target/allure-report/index.html` in any browser.

### Generate & Serve Interactively
```powershell
mvn allure:serve
```

> Uses `io.qameta.allure:allure-maven`, so no global Allure CLI installation is required.

