# Payment Validation Engine 

An automated testing framework for banking payment flows using **Cucumber, Selenium, and Java**.

## Project Overview
This project automates the end-to-end Bill Pay functionality on ParaBank and validates the backend logic for financial message transformation.

### Key Logic Handled:
- **UI Automation:** Navigates ParaBank, handles login, and processes bill payments.
- **SWIFT MT103 Generation:** Simulates the creation of a SWIFT MT103 (Block 4) message based on UI input.
- **ISO 20022 Transformation:** Validates the conversion of the payment data into the modern **pacs.008** (ISO 20022) XML format.

## Tech Stack
- **Language:** Java 22
- **BDD Framework:** Cucumber
- **Automation:** Selenium WebDriver
- **Build Tool:** Maven
