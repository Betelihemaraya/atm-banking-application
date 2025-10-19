# 🏦 ATM Banking Application

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)
[![NetBeans](https://img.shields.io/badge/NetBeans-IDE-green.svg)](https://netbeans.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A comprehensive Java-based ATM Banking Application that provides secure banking operations through an intuitive graphical user interface. This application simulates real-world ATM functionality with database integration and user authentication.

## 🎯 Purpose & Problem Solved

This application addresses the need for a secure, user-friendly banking system that allows customers to:
- Perform basic banking operations without visiting a physical bank
- Access account information securely
- Conduct transactions with proper authentication
- Manage personal banking data efficiently

The system eliminates the need for physical bank visits for routine transactions while maintaining high security standards.

## 🛠️ Technologies Used

- **Java 11+** - Core programming language
- **MySQL 8.0+** - Database management system
- **JDBC** - Database connectivity
- **Swing/AWT** - Graphical User Interface
- **NetBeans IDE** - Development environment

## ✨ Features Implemented

### Core Functionality
- 🔐 **Secure Login System** - User authentication with PIN verification
- 👤 **User Registration** - Multi-step signup process with validation
- 💰 **Deposit Operations** - Cash and check deposit functionality
- 💸 **Withdrawal Operations** - Secure cash withdrawal with balance checks
- 📊 **Balance Enquiry** - Real-time account balance display
- 📋 **Mini Statement** - Transaction history and account summary
- 🔑 **PIN Management** - Secure PIN change functionality
- 💳 **Transaction History** - Complete transaction logging

### User Experience
- 🎨 **Intuitive GUI** - Clean, modern interface design
- 📱 **Responsive Design** - Optimized for different screen sizes
- ⚡ **Fast Performance** - Efficient database operations
- 🔒 **Security First** - Secure data handling and validation

### Code Quality
- 🏗️ **Modular Architecture** - Well-organized class structure
- 📝 **Clean Code** - Readable and maintainable codebase
- 🧪 **Error Handling** - Comprehensive exception management
- 📚 **Documentation** - Well-documented code and methods

## 🚀 How to Run the Project

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- MySQL Server 8.0 or higher
- NetBeans IDE (recommended) or any Java IDE

### Installation Steps

1. **Clone the Repository**
   ```bash
   git clone https://github.com/Betelihemaraya/atm-banking-application.git
   cd atm-banking-application
   ```

2. **Database Setup**
   ```sql
   CREATE DATABASE bank_management;
   USE bank_management;
   
   CREATE TABLE users (
       id INT PRIMARY KEY AUTO_INCREMENT,
       card_number VARCHAR(20) UNIQUE,
       pin VARCHAR(10),
       name VARCHAR(100),
       phone VARCHAR(15),
       email VARCHAR(100),
       balance DECIMAL(10,2) DEFAULT 0.00
   );
   
   CREATE TABLE transactions (
       id INT PRIMARY KEY AUTO_INCREMENT,
       card_number VARCHAR(20),
       transaction_type VARCHAR(20),
       amount DECIMAL(10,2),
       transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
       FOREIGN KEY (card_number) REFERENCES users(card_number)
   );
   ```

3. **Configure Database Connection**
   - Update the database connection details in `Conn.java`
   - Modify the connection URL, username, and password as needed

4. **Run the Application**
   ```bash
   # Compile the project
   javac -cp "mysql-connector-java.jar" src/main/java/bank/management/system/*.java
   
   # Run the application
   java -cp ".:mysql-connector-java.jar" bank.management.system.Login
   ```

### NetBeans IDE Setup
1. Open NetBeans IDE
2. File → Open Project → Select the project folder
3. Right-click on the project → Run

## 📁 Project Structure

```
atm-banking-application/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── bank/
│   │           └── management/
│   │               └── system/
│   │                   ├── Login.java              # Main login interface
│   │                   ├── SignupOne.java          # First step of registration
│   │                   ├── SignupTwo.java          # Second step of registration
│   │                   ├── SignupThree.java        # Final step of registration
│   │                   ├── Deposit.java            # Deposit functionality
│   │                   ├── Withdraw.java           # Withdrawal functionality
│   │                   ├── BalanceEnquiry.java     # Balance checking
│   │                   ├── MiniStatement.java      # Transaction history
│   │                   ├── PinChange.java          # PIN management
│   │                   ├── Transactions.java        # Transaction processing
│   │                   ├── Cash.java               # Cash handling
│   │                   └── Conn.java               # Database connection
│   └── test/
│       └── java/
│           └── BankSystemTest.java                 # Test cases
├── assets/
│   ├── atm.jpg                                      # ATM interface image
│   ├── atmcard.jpg                                  # ATM card image
│   ├── cash.jpg                                     # Cash image
│   ├── logo.jpg                                     # Bank logo
│   └── R.png                                        # Additional resources
├── tests/
│   └── BankSystemTest.java                         # Comprehensive test suite
├── docs/
│   └── API_Documentation.md                         # API documentation
├── README.md                                        # Project documentation
├── LICENSE                                          # MIT License
├── .gitignore                                       # Git ignore rules
├── daily.md                                         # Daily progress log
└── pom.xml                                          # Maven configuration
```

## 🤝 Contributing Guidelines

We welcome contributions to improve the ATM Banking Application! Please follow these guidelines:

### How to Contribute
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Code Standards
- Follow Java naming conventions
- Add comments for complex logic
- Write unit tests for new features
- Ensure all tests pass before submitting

### Reporting Issues
- Use the GitHub issue tracker
- Provide detailed description of the bug
- Include steps to reproduce the issue
- Specify your Java and MySQL versions

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Betelihem Araya**
- GitHub: [@Betelihemaraya](https://github.com/Betelihemaraya)
- LinkedIn: [Betelihem Araya](https://linkedin.com/in/betelihem-araya)

## 🙏 Acknowledgments

- Thanks to the Java community for excellent documentation
- MySQL team for robust database solutions
- NetBeans team for the comprehensive IDE
- All contributors who helped improve this project

## 📈 Future Enhancements

- [ ] Mobile app version
- [ ] Biometric authentication
- [ ] Multi-language support
- [ ] Advanced reporting features
- [ ] API integration for external services

---

⭐ If you found this project helpful, please give it a star on GitHub!
