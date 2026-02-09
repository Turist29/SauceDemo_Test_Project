# 🚀 SauceDemo UI Automation Project

This repository contains a robust UI Automation Suite for the **SauceDemo (Swag Labs)** e-commerce website. The project is designed to demonstrate professional software testing practices, focusing on maintainability, readability, and reliability.

## 🛠 Tech Stack
* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Design Pattern:** Page Object Model (POM)
* **Build Tool:** Maven
* **Reporting:** TestNG Default Reports

## 🏗 Project Architecture (POM)
This project follows the **Page Object Model (POM)** design pattern to enhance code reusability and reduce maintenance efforts:
- **Pages:** Contains web elements and page-specific methods (Encapsulation).
- **Tests:** Contains the actual test scripts and assertions.
- **Utilities:** (Planned) Custom methods for synchronization and configuration management.

## 🧪 Test Scenarios
The following end-to-end (E2E) scenarios are covered:
1. **Authentication:** Valid login, invalid login, and logout flows.
2. **Product Management:** Sorting products by price/name, adding items to the cart.
3. **Checkout Workflow:** Full checkout process from cart to "Thank You" page.
4. **Validation:** Verifying error messages and UI consistency.

## 🚦 Getting Started
To run the tests locally, follow these steps:

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Turist29/SauceDemo_Test_Project.git](https://github.com/Turist29/SauceDemo_Test_Project.git)
