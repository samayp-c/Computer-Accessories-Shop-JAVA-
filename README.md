# Computer Accessories Shop System

A desktop Java application for managing a computer accessories retailer, covering stock control, customer and admin roles, sales, and payment processing. Built as a university coursework project (grade: 72%).

## Features

- **Role-based access** - separate login, customer, and admin interfaces
- **Stock management** - add, update, and track inventory (handled by `StockManager`)
- **Product modelling** - products organised by category and connectivity type using an object-oriented class hierarchy
- **Multiple payment methods** - credit card and PayPal, built on a shared `Payment` abstraction
- **Receipts** - generated on purchase
- **Input validation and error handling** throughout

## Tech stack

- **Language:** Java
- **GUI:** Java Swing (`LoginFrame`, `CustomerFrame`, `AdminFrame`)
- **Design:** Object-oriented - abstraction, inheritance, and polymorphism across products and payment types
- **Persistence:** File I/O

## How to run

1. Clone the repository:
   ```
   git clone https://github.com/YOURUSERNAME/computer-accessories-shop.git
   ```
2. Compile the source files:
   ```
   javac src/*.java
   ```
3. Run the application (entry point is the login window):
   ```
   java -cp src LoginFrame
   ```

## Screenshots
<img width="400" height="300" alt="image" src="https://github.com/user-attachments/assets/bca9446f-bdae-4142-82a2-ce6682fa2412" />
<img width="400" height="300" alt="image" src="https://github.com/user-attachments/assets/a14f484f-9630-4b22-a830-e022c647b67e" />
<img width="400" height="300" alt="image" src="https://github.com/user-attachments/assets/e7ff99d5-4f08-4556-b349-41a91cdf445c" />
<img width="400" height="300" alt="image" src="https://github.com/user-attachments/assets/4bf99210-0bef-4a36-9993-cc3f8be057c3" />
<img width="400" height="300" alt="image" src="https://github.com/user-attachments/assets/24163ea4-d14c-436d-ac59-f24983d3bdba" />
<img width="400" height="300" alt="image" src="https://github.com/user-attachments/assets/8b927130-e615-4b8f-bd4e-7ca90de8ed0d" />

## What I'd improve now

Building this early in my degree, I'd now separate the UI, business logic, and data layers more cleanly (e.g. MVC), replace flat-file storage with a proper database, and add unit tests around the stock and payment logic. I've since applied these practices in later projects and during my placement year at Jaguar Land Rover, where I built automated test suites integrated into CI/CD pipelines.
