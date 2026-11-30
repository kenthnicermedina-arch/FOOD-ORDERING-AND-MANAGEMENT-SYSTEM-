# Food Ordering and Management System

## Project Title
Food Ordering and Management System

## Project Description

The Development of an Ordering and Management System is a console-based Java application designed to streamline food ordering and business operations for small food establishments. Customers can browse the available menu, select their preferred food and beverage items, specify the quantity they want, and view the total cost of their order instantly. The system also includes a voucher redemption feature that allows customers to enter a voucher code to apply discounts to their total bill. Additionally, a password-protected administrative panel enables business owners to monitor sales performance, track total earnings, view the number of orders for each item, and identify the most ordered and least ordered products. All data such as menu items, order records, and voucher information is stored in text files, ensuring that all records remain available and consistent each time the program is run.

## Problem Being Addressed

Manual food ordering processes are often slow and inefficient, leading to longer customer waiting times and higher chances of order errors. Taking orders by hand makes it difficult to keep accurate records, track sales performance, and monitor which items are popular or not. Small food establishments typically do not have access to expensive or complex software solutions, making it hard for them to calculate daily earnings, review order trends, and maintain consistent business records. This project addresses these issues by providing a simple, automated system that streamlines the ordering process and organizes sales data without requiring complex infrastructure.

## Project Objectives
-Develop a straightforward ordering workflow that customers can navigate easily.
-Enable voucher redemption to automatically apply discounts to customer orders.
-Provide administrators with clear visibility over sales performance and order statistics.
-Ensure all records persist between sessions using reliable file-based storage.
-Illustrate key Object-Oriented Programming principles through a working application.

## Target Users

- Customers: individuals who want to browse the menu, place food orders, specify quantities, view total costs, and redeem discount vouchers.
- Administrators / Business Owners: personnel responsible for monitoring sales records, tracking total earnings, and reviewing order statistics such as the most ordered and least ordered items.
  
## Main Features
-Organized menu with food and drink options across multiple categories.
-Interactive ordering process that supports multiple items and custom quantities.
-Voucher validation system that computes discount amounts instantly.
-Password-protected administrator panel showing order volumes, revenue figures, and item rankings.
-Automatic saving and loading of menu items, orders, and voucher records.

## Technologies Used
-Java Programming Language
-Text files for local data storage
-Any Java-compatible IDE or command-line tools

## Team Members and Roles
Medina, Kenth Nicer E / Project Leader

Borillo, Raine Adrian M. / Lead Programmer
De Torres, Julius Benedict M. / Documentation
Ligutan, Christian Edzel S. / System/Design Lead

## OOP Concepts Demonstrated

### Encapsulation
Encapsulation restricts direct access to an object's internal data, allowing modification only through defined methods. This protects data integrity and prevents unintended changes from external code.

public class FoodItem {
    private String name;
    private double price;
    private int orderCount;

    public FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
        this.orderCount = 0;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getOrderCount() { return orderCount; }

    public void incrementOrderCount(int quantity) {
        if (quantity > 0) {
            this.orderCount += quantity;
        }
    }
}

### Inheritance
Inheritance enables the creation of new classes based on existing ones, allowing attributes and methods to be reused and extended without duplication.

public class User {
    protected String username;
    protected String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String inputUser, String inputPass) {
        return username.equals(inputUser) && password.equals(inputPass);
    }
}

public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    public void viewSalesReport(double totalEarnings, FoodItem[] menu) {
        System.out.println("Total Earnings: " + totalEarnings);
    }
}

### Abstraction
Abstraction conceals complex implementation details while exposing only essential functionality to the user. This simplifies interaction with the system and reduces dependency on internal code structure.

public abstract class Voucher {
    protected String code;

    public Voucher(String code) {
        this.code = code;
    }

    public abstract boolean isValid(String inputCode);
    public abstract double applyDiscount(double totalAmount);
}

### Polymorphism
Polymorphism allows objects of different classes to be treated as instances of a common superclass, with method behavior determined by the actual object type at runtime.

public class PercentageVoucher extends Voucher {
    private double discountRate;

    public PercentageVoucher(String code, double rate) {
        super(code);
        this.discountRate = rate;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * (1 - discountRate);
    }

    @Override
    public boolean isValid(String inputCode) {
        return code.equalsIgnoreCase(inputCode);
    }
}


## Instructions for Running the Program
Ensure Java is installed on your computer.
Save all Java source files in the same directory.
Open your terminal and navigate to that project folder.
Compile the program: javac MainApp.java
Run the program: java MainApp
Administrator login details — Username: admin, Password: admin123

## Sample Screenshots

### Main Menu
![Main Menu](https://github.com/kenthnicermedina-arch/FOOD-ORDERING-AND-MANAGEMENT-SYSTEM-/blob/ed40f6232684309943baa54e2801278e7af3a666/src/main_menu.png.PNG)

### Ordering Process
![Order Process](https://github.com/kenthnicermedina-arch/FOOD-ORDERING-AND-MANAGEMENT-SYSTEM-/blob/0a398a9081aea46192210fcb4f1d5c265234583d/src/11.PNG)

![Order Process](https://github.com/kenthnicermedina-arch/FOOD-ORDERING-AND-MANAGEMENT-SYSTEM-/blob/5d8dfb8b2a66b4ac398c95b7bb63c2d4bd57db53/src/12.PNG)

### Voucher Applied
![Voucher Discount](https://github.com/kenthnicermedina-arch/FOOD-ORDERING-AND-MANAGEMENT-SYSTEM-/blob/826550190152ef92923efc9a361af0bf97229f00/src/13.PNG)

![Voucher Discount](https://github.com/kenthnicermedina-arch/FOOD-ORDERING-AND-MANAGEMENT-SYSTEM-/blob/0cb5b7fde6b557ca96026206c3e23a2caa405c9e/src/14.PNG)

### Admin Panel
![Admin Panel](https://github.com/kenthnicermedina-arch/FOOD-ORDERING-AND-MANAGEMENT-SYSTEM-/blob/5bfedf879effca49101f474b1bc91dc21f4f0120/src/15.PNG)

## Known Limitations
The program operates through a text console with no graphical interface.
Data storage is limited to simple text files, which may not be ideal for very large datasets.
Only one administrator account is included in the current version.
Voucher details must be updated directly in the source code.

## Future Improvements
Create a graphical user interface for improved usability.
Allow administrators to add, edit, or remove menu items directly within the system.
Implement multiple user accounts with different permission levels.
Generate detailed sales reports that can be filtered by date.
Add receipt generation and order tracking features.

## Project Contributors
Borillo, Raine Adrian M.

De Torres, Julius Benedict M.

Ligutan, Christian Edzel S.

Medina, Kenth Nicer E.
