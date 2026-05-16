# Smart Loan Management System - Solo Presentation Script

## A. Introduction

Good day po sir/ma'am. I am **[Your Name]**, and I will be presenting my Java OOP project titled **Smart Loan Management System**.

This system is a desktop-based loan management application made using **Java Swing** for the user interface and **MySQL** for the database. The main purpose of the system is to help manage borrowers, loans, and transactions in a more organized way.

In this project, I applied Java OOP concepts such as **Encapsulation, Inheritance, Polymorphism, and Abstraction**. I also included input validation, exception handling, database operations, and a modern login/dashboard interface.

Code to show:

- Main entry point: `src/main/java/com/smartloan/Main.java`
- Login UI: `src/main/java/com/smartloan/view/LoginView.java`
- Dashboard UI: `src/main/java/com/smartloan/view/DashboardView.java`
- Database schema: `schema.sql`

## B. My Role and Contributions

Since solo po ako sa project na ito, I handled all parts of the system.

For the **User Interface Design**, I created the login page, dashboard, sidebar navigation, borrower form, loan form, transactions view, analytics view, and settings view. I also improved the login page with real-time validation and a modern dark glassmorphism style.

Code to show:

- Login page design: `src/main/java/com/smartloan/view/LoginView.java`
- Dashboard and sidebar: `src/main/java/com/smartloan/view/DashboardView.java`
- Borrower form: `src/main/java/com/smartloan/view/BorrowerFormView.java`
- Loan form: `src/main/java/com/smartloan/view/LoanFormView.java`

For the **Validation Methods**, I added checks to prevent invalid input. For example, the login page checks the username and password while the user is typing. The borrower and loan forms also validate fields like email, phone number, credit score, loan amount, interest rate, and loan term.

Code to show:

- Login real-time validation: `src/main/java/com/smartloan/view/LoginView.java`
- General input validation: `src/main/java/com/smartloan/util/InputValidator.java`
- Borrower validation logic: `src/main/java/com/smartloan/service/BorrowerService.java`
- Loan validation logic: `src/main/java/com/smartloan/service/LoanService.java`

For the **Database and Logic**, I used DAO classes to separate database operations from the user interface. This means the UI does not directly talk to the database. Instead, requests pass through controllers, services, and DAO classes.

Code to show:

- Database connection: `src/main/java/com/smartloan/util/DatabaseConnection.java`
- User DAO: `src/main/java/com/smartloan/dao/UserDAOImpl.java`
- Borrower DAO: `src/main/java/com/smartloan/dao/BorrowerDAOImpl.java`
- Loan DAO: `src/main/java/com/smartloan/dao/LoanDAOImpl.java`
- Transaction DAO: `src/main/java/com/smartloan/dao/TransactionDAOImpl.java`
- Database tables and sample data: `schema.sql`

For the **OOP Structure**, I organized the system into model classes, service classes, DAO classes, controllers, and views. This makes the project easier to understand and maintain.

Code to show:

- Model classes: `src/main/java/com/smartloan/model`
- Service classes: `src/main/java/com/smartloan/service`
- DAO classes: `src/main/java/com/smartloan/dao`
- Controller classes: `src/main/java/com/smartloan/controller`
- View classes: `src/main/java/com/smartloan/view`

For **Exception Handling**, I used try-catch blocks so the system can handle errors properly instead of crashing immediately. For example, login errors, database errors, and invalid input errors show messages to the user.

Code to show:

- Login exception handling: `src/main/java/com/smartloan/controller/LoginController.java`
- Borrower save handling: `src/main/java/com/smartloan/controller/BorrowerController.java`
- Loan save handling: `src/main/java/com/smartloan/controller/LoanController.java`
- Database error handling: DAO classes inside `src/main/java/com/smartloan/dao`

## C. System Demonstration

First, I will run the program from `Main.java`.

Code to show:

- `src/main/java/com/smartloan/Main.java`

When the system starts, it opens the **Smart Loan - Login** window. The default login account is:

- Username: `admin`
- Password: `admin123`

On the login page, I added real-time validation. Habang nagta-type yung user, the system checks if the username and password are valid. If the input is invalid, the border changes color and an error message appears. The login button is disabled until both fields are valid.

Code to show:

- Real-time validation and login UI: `src/main/java/com/smartloan/view/LoginView.java`
- Login action handling: `src/main/java/com/smartloan/controller/LoginController.java`
- Authentication logic: `src/main/java/com/smartloan/service/UserService.java`
- Password checking: `src/main/java/com/smartloan/util/PasswordHasher.java`

After logging in, the system opens the **Dashboard**. The dashboard shows summary cards such as total borrowers, active loans, total revenue, and default rate. It also includes charts for loan type distribution and borrower risk level.

Code to show:

- Dashboard screen: `src/main/java/com/smartloan/view/DashboardView.java`
- Dashboard data logic: `src/main/java/com/smartloan/service/DashboardService.java`
- Dashboard controller: `src/main/java/com/smartloan/controller/DashboardController.java`

On the sidebar, there are navigation buttons:

- **Dashboard** shows the main overview.
- **Borrowers** opens the borrower registration form.
- **Loans** opens the loan creation form.
- **Transactions** shows transaction records from the database.
- **Analytics** shows chart-based reports.
- **Settings** shows basic system information.
- **Logout** returns to the login page.

Code to show:

- Sidebar navigation: `src/main/java/com/smartloan/view/DashboardView.java`
- Navigation handling: `src/main/java/com/smartloan/controller/DashboardController.java`

For the borrower feature, I can add borrower details like first name, last name, email, phone, address, and credit score. The system validates the input before saving.

Code to show:

- Borrower form: `src/main/java/com/smartloan/view/BorrowerFormView.java`
- Borrower controller: `src/main/java/com/smartloan/controller/BorrowerController.java`
- Borrower service: `src/main/java/com/smartloan/service/BorrowerService.java`
- Borrower model: `src/main/java/com/smartloan/model/Borrower.java`

For the loan feature, I can create loans by selecting a borrower, loan type, principal amount, interest rate, term, and start date. The system calculates the monthly payment and saves the loan if it meets the rules.

Code to show:

- Loan form: `src/main/java/com/smartloan/view/LoanFormView.java`
- Loan controller: `src/main/java/com/smartloan/controller/LoanController.java`
- Loan service: `src/main/java/com/smartloan/service/LoanService.java`
- Loan calculator: `src/main/java/com/smartloan/util/LoanCalculator.java`

For transactions, the system displays transaction records from the database. This helps track payments, early payments, and late fees.

Code to show:

- Transaction model: `src/main/java/com/smartloan/model/Transaction.java`
- Transaction service: `src/main/java/com/smartloan/service/TransactionService.java`
- Transaction DAO: `src/main/java/com/smartloan/dao/TransactionDAOImpl.java`
- Transactions UI table: `src/main/java/com/smartloan/view/DashboardView.java`

## D. OOP Concept Explanation

### Encapsulation

Encapsulation means hiding data by making variables private and accessing them through getters and setters.

In my system, model classes use private fields. For example, the `Borrower` class has private variables like `firstName`, `lastName`, `email`, `creditScore`, and `riskLevel`. These are accessed using getter and setter methods.

So instead of directly changing the variable from outside the class, the system uses methods like `getFirstName()`, `setFirstName()`, `getCreditScore()`, and `setCreditScore()`.

Code to show:

- `src/main/java/com/smartloan/model/Borrower.java`
- `src/main/java/com/smartloan/model/Loan.java`
- `src/main/java/com/smartloan/model/Transaction.java`
- `src/main/java/com/smartloan/model/AbstractUser.java`

### Inheritance

Inheritance means a child class can reuse properties and methods from a parent class.

In my system, the parent class is `Loan`. The child classes are `PersonalLoan`, `BusinessLoan`, and `HomeLoan`. These classes inherit common loan properties like principal amount, interest rate, term months, monthly payment, start date, end date, and status.

Code to show:

- Parent class: `src/main/java/com/smartloan/model/Loan.java`
- Child class: `src/main/java/com/smartloan/model/PersonalLoan.java`
- Child class: `src/main/java/com/smartloan/model/BusinessLoan.java`
- Child class: `src/main/java/com/smartloan/model/HomeLoan.java`

### Polymorphism

Polymorphism means the same method can behave differently depending on the object.

In my system, the method `isEligibleForLoan()` is used in loan classes. The base `Loan` class has a general eligibility check, while `PersonalLoan`, `BusinessLoan`, and `HomeLoan` apply specific rules such as maximum principal amount and interest rate range.

So kahit pareho silang loan, iba-iba yung rules depending on the loan type.

Code to show:

- General method: `src/main/java/com/smartloan/model/Loan.java`
- Personal loan override: `src/main/java/com/smartloan/model/PersonalLoan.java`
- Business loan override: `src/main/java/com/smartloan/model/BusinessLoan.java`
- Home loan override: `src/main/java/com/smartloan/model/HomeLoan.java`
- Loan creation by type: `src/main/java/com/smartloan/service/LoanService.java`

### Abstraction

Abstraction means showing only the important behavior and hiding unnecessary implementation details.

In my system, abstraction is applied using the abstract class `Loan` and the interface `ILoanProcessor`. The interface defines methods for loan processing, while the actual implementation is handled by the loan classes.

This helps keep the design clean because the system knows what a loan should do, without exposing every internal detail.

Code to show:

- Interface: `src/main/java/com/smartloan/model/ILoanProcessor.java`
- Abstract class: `src/main/java/com/smartloan/model/Loan.java`
- Concrete loan classes: `src/main/java/com/smartloan/model/PersonalLoan.java`, `BusinessLoan.java`, `HomeLoan.java`

## E. Question and Answer Portion

### 1. What is Encapsulation and how was it implemented in your system?

Encapsulation is data hiding. It means the variables inside a class are private, and other classes can only access or update them through getters and setters.

In my system, classes like `Borrower`, `Loan`, `Transaction`, and `AbstractUser` use private variables. For example, in `Borrower.java`, the credit score is private, and it is updated through `setCreditScore()`. This is useful because I can also update the risk level whenever the credit score changes.

Code to show:

- `src/main/java/com/smartloan/model/Borrower.java`
- `src/main/java/com/smartloan/model/Loan.java`

### 2. Differentiate Inheritance and Polymorphism. Provide examples from your system.

Inheritance is when a child class gets properties and methods from a parent class. In my system, `PersonalLoan`, `BusinessLoan`, and `HomeLoan` inherit from the `Loan` class.

Polymorphism is when the same method can behave differently depending on the object. In my system, `isEligibleForLoan()` is used by different loan types, but each loan type can apply different eligibility rules.

Code to show:

- `src/main/java/com/smartloan/model/Loan.java`
- `src/main/java/com/smartloan/model/PersonalLoan.java`
- `src/main/java/com/smartloan/model/BusinessLoan.java`
- `src/main/java/com/smartloan/model/HomeLoan.java`

### 3. Why is Input Validation important in system development?

Input validation is important because it prevents wrong or incomplete data from entering the system. Without validation, users might enter blank fields, invalid emails, invalid credit scores, negative loan amounts, or wrong dates.

If walang validation, possible magkaroon ng wrong calculations, database errors, or system crashes. In this system, validation helps make the data more accurate and reliable.

Code to show:

- `src/main/java/com/smartloan/util/InputValidator.java`
- `src/main/java/com/smartloan/view/LoginView.java`
- `src/main/java/com/smartloan/service/BorrowerService.java`
- `src/main/java/com/smartloan/service/LoanService.java`

### 4. What is the purpose of Exception Handling in Java?

Exception handling prevents the program from crashing when an error happens. Using try-catch, the program can catch the error and show a proper message to the user.

For example, if the database connection fails or login fails, the system can show an error message instead of closing suddenly.

Code to show:

- `src/main/java/com/smartloan/controller/LoginController.java`
- `src/main/java/com/smartloan/controller/BorrowerController.java`
- `src/main/java/com/smartloan/controller/LoanController.java`
- DAO classes in `src/main/java/com/smartloan/dao`

### 5. How did Object-Oriented Programming improve your system design?

OOP improved my system because it made the code more organized. Each class has its own responsibility.

For example, model classes represent data, DAO classes handle database operations, service classes handle business logic, controller classes handle user actions, and view classes handle the interface.

Dahil separated yung responsibilities, mas madali siyang basahin, i-debug, and i-improve.

Code to show:

- Models: `src/main/java/com/smartloan/model`
- DAOs: `src/main/java/com/smartloan/dao`
- Services: `src/main/java/com/smartloan/service`
- Controllers: `src/main/java/com/smartloan/controller`
- Views: `src/main/java/com/smartloan/view`

## Closing Statement

To summarize, the **Smart Loan Management System** is a Java desktop application that manages borrowers, loans, and transactions. It uses MySQL for storing data, Java Swing for the interface, and Java OOP principles for the system design.

This project helped me apply important programming concepts such as validation, exception handling, database operations, and object-oriented programming.

That ends my presentation. Thank you po.
