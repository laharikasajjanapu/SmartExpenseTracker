# 💰 Smart Expense Tracker

### Full Stack Application using Spring Boot + React.js + MySQL

## 📌 Project Overview

The **Smart Expense Tracker** is a full-stack web application developed using Spring Boot, React.js, and MySQL.

This application helps users manage and track their daily expenses efficiently. Users can add, view, update, delete, and categorize their expenses while maintaining important details such as expense amount, payment mode, merchant name, location, and expense date.

The backend is developed using Spring Boot, Spring Data JPA, Hibernate, and RESTful APIs. React.js provides an interactive user interface and communicates with backend APIs using Axios.

## 🚀 Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- RESTful APIs
- Maven

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- Axios
- Bootstrap

### Database
- MySQL

### Development Tools
- Eclipse IDE
- Visual Studio Code
- MySQL Workbench
- Postman
- Git & GitHub

## ✨ Key Features

- Add new expenses.
- View all expenses.
- Retrieve expense details using Expense ID.
- Update existing expense details.
- Delete expenses.
- Search expenses based on category.
- Maintain expense descriptions.
- Track expenses based on payment modes.
- Store merchant and location details.
- Maintain expense dates and amounts.

## 📋 Expense Properties

| Property | Data Type | Description |
|---|---|---|
| expenseId | Long | Unique Expense ID |
| title | String | Expense Title |
| description | String | Expense Description |
| amount | BigDecimal | Expense Amount |
| category | String | Expense Category |
| paymentMode | String | Payment Method |
| expenseDate | LocalDate | Expense Date |
| merchantName | String | Merchant Name |
| location | String | Expense Location |

## 🔗 REST API Endpoints

**Base URL:** `http://localhost:9999/expense`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create New Expense |
| GET | `/getExpenses` | Get All Expenses |
| GET | `/getExpense/{expenseId}` | Get Expense By ID |
| GET | `/getExpense/cat/{category}` | Get Expenses By Category |
| PUT | `/update/{expenseId}` | Update Expense |
| DELETE | `/del/{expenseId}` | Delete Expense |
| GET | `/hello` | Test API |

## 📦 Sample JSON Request

**POST – `/expense/create`**

```json
    {
        "amount": 2500.50,
        "category": "Food",
        "description": "Monthly grocery purchases",
        "expenseDate": "2026-12-10",
        "expenseId": 2,
        "location": "Hyderabad",
        "merchantName": "Reliance Smart",
        "paymentMode": "UPI",
        "title": "Grocery Shopping"
    }
```

## 🏗️ Backend Architecture

The application follows a layered architecture.

```text
React Frontend
      |
      | HTTP Requests (Axios)
      |
Spring Boot REST Controller
      |
      |
Service Layer
      |
      |
Repository Layer
      |
      |
Hibernate / JPA
      |
      |
MySQL Database
```

### Backend Package Structure

```text
com.vcube.expensetracker
       |
       |-- controller
       |      |-- ExpenseController.java
       |
       |-- service
       |      |-- ExpenseTrackerService.java
       |      |-- ExpenseTrackerServiceImpl.java
       |
       |-- repository
       |      |-- ExpenseTrackerRepo.java
       |
       |-- model
       |      |-- ExpenseTracker.java
       |
       |-- ExpenseTrackerApplication.java
```

## ⚙️ Backend Setup Instructions

**Step 1:** Clone the repository.

```bash
git clone <your-github-repository-url>
```

**Step 2:** Open the backend project in Eclipse or IntelliJ IDEA.

**Step 3:** Create a MySQL database.

```sql
CREATE DATABASE expensetracker;
```

**Step 4:** Configure the database connection using environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

**Step 5:** Install Maven dependencies and run the Spring Boot application.

**Backend URL:**

`http://localhost:9999`

## ⚛️ Frontend Setup Instructions

**Step 1:** Navigate to the React frontend directory.

**Step 2:** Install the required dependencies.

```bash
npm install
```

**Step 3:** Configure Axios with the Spring Boot backend URL.

**Step 4:** Start the React application.

```bash
npm start
```

**Frontend URL:**

`http://localhost:3000`

Ensure that CORS is enabled on the backend for the React frontend origin.

## 🧪 API Testing

Use Postman to test all REST API operations.

Test the following operations:

- Create Expense
- Retrieve All Expenses
- Retrieve Expense By ID
- Retrieve Expenses By Category
- Update Expense
- Delete Expense

## 🎯 Learning Outcomes

Through this project, I gained practical understanding of:

- Spring Boot REST API development.
- Layered architecture.
- Dependency Injection.
- Spring Data JPA and Hibernate.
- CRUD operations.
- MySQL database integration.
- React.js frontend integration.
- Axios API communication.
- HTTP methods and status codes.
- Full Stack Application Development.

## 🔮 Future Enhancements

- User Registration and Login.
- Spring Security with JWT Authentication.
- Monthly and Yearly Expense Reports.
- Expense Category-wise Analysis.
- Dashboard with Charts.
- Pagination and Sorting.
- Search by Date Range.
- Budget Management.
- Export Expense Reports to PDF and Excel.

## 👨‍💻 Author

**Laharika Sajjanapu**

Java Full Stack Developer | B.Tech CSE

Java | Spring Boot | REST APIs | MySQL | React.js

---

⭐ If you find this project useful, don't forget to star the repository!

**Happy Coding! 🚀**
