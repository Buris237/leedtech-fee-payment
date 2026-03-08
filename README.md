# LeedTech Fee Payment API

## Project Overview

This project is a **Spring Boot REST API** that processes **one-time student fee payments**.
The API accepts payment details, validates the student account, calculates incentives, and returns a payment response.

The system follows a **layered architecture**:

* Controller
* Service
* Repository
* Model
* Utility

---

# Technologies Used

* Java
* Spring Boot
* Gradle
* Lombok
* REST API
* IntelliJ IDEA

---

# Project Structure

```
com.leedtech.fee_payment
│
├── controller
│   └── FeePaymentController.java
│
├── service
│   └── FeePaymentService.java
│
├── repository
│   └── StudentRepository.java
│
├── model
│   ├── StudentAccount.java
│   ├── FeePaymentRequest.java
│   └── FeePaymentResponse.java
│
├── util
│   ├── IncentiveCalculator.java
│   └── DateUtil.java
│
└── LeedTechApplication.java
```

---

# API Endpoint

### Process One-Time Fee Payment

**POST**

```
/api/one-time-fee-payment
```

### Request Body

```
{
  "studentId": "STU1001",
  "amount": 500,
  "paymentDate": "2026-03-08"
}
```

### Response Example

```
{
  "status": "SUCCESS",
  "message": "Payment processed successfully",
  "incentive": 25
}
```

---

# Business Logic

The API performs the following operations:

1. Validate that the **student account exists**
2. Verify the **payment date**
3. Calculate **incentive amount**
4. Process the payment
5. Return the payment result

---

# How to Run the Project

### 1 Install Requirements

* Java 17 or later
* IntelliJ IDEA
* Gradle

### 2 Clone the Project

```
git clone https://github.com/Buris237/leedtech-fee-payment
```

### 3 Run the Application

Open the project in IntelliJ and run:

```
LeedTechApplication.java
```

The server will start on:

```
http://localhost:8080
```

---

# Testing the API

You can test the API using:

* Postman
* Curl
* Browser extension REST clients

Example:

```
POST http://localhost:8080/api/one-time-fee-payment
```

---

# Author

Developed for the **LeedTech Fee Payment System**.
