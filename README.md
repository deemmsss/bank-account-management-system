# BMO Banking System

A Java application for Bank of Montreal (BMO) to manage client accounts and loyalty programs. Developed as part of INFO-5100 coursework.

## Project Overview

This application helps BMO clients manage their savings accounts, checking accounts, investment accounts, and loan accounts. It also implements a loyalty rewards program where clients can earn points and redeem them for rewards.

## UML Class Diagram

The system design is located at the root folder ```bmo-banking-system.pdf ```

## Project Structure

```
BankApplicationSystem/
├── src/
│   └── bankapplicationsystem/
│       ├── Account.java              # Abstract base class for all accounts
│       ├── SavingsAccount.java       # Savings account with interest rate
│       ├── CheckingAccount.java      # Checking account with overdraft
│       ├── InvestmentAccount.java    # Investment account with risk level
│       ├── LoanAccount.java          # Loan account (no nickname allowed)
│       ├── Client.java               # Abstract base class for all clients
│       ├── BMOClient.java            # Abstract class for BMO clients
│       ├── Minor.java                # Minor client type
│       ├── Student.java              # Student client type
│       ├── Adult.java                # Abstract class for adult clients
│       ├── Investor.java             # Investor client type
│       ├── Individual.java           # Individual client type
│       ├── SmallBusiness.java        # Small business client type
│       ├── LargeBusiness.java        # Large business client type
│       ├── OtherBankClient.java      # Non-BMO client tracking
│       ├── LoyaltyProgram.java       # Rewards program management
│       ├── LoyaltyMembership.java    # Client membership in loyalty program
│       ├── Reward.java               # Reward/perk definitions
│       ├── Purchase.java             # Reward purchase records
│       └── BankApplicationSystem.java # Main class with demo
└── docs/
    └── bmo-banking-system.pdf       # UML class diagram
```

## Class Hierarchy

### Account Hierarchy
```
Account (abstract)
├── SavingsAccount
├── CheckingAccount
├── InvestmentAccount
└── LoanAccount
```

### Client Hierarchy
```
Client (abstract)
├── BMOClient (abstract)
│   ├── Minor
│   ├── Student
│   └── Adult (abstract)
│       ├── Investor
│       ├── Individual
│       ├── SmallBusiness
│       └── LargeBusiness
└── OtherBankClient
```

### Loyalty Program Classes
```
LoyaltyProgram ──offers──> Reward
      │
      └──enrolls──> LoyaltyMembership ──makes──> Purchase ──for──> Reward
```

## Features

### Account Management
- Unique account numbers enforced across all accounts
- Interest rates for savings and loan accounts
- Nicknames allowed for all accounts except loan accounts
- Account transfer between clients

### Client Management
- Support for multiple client types (minors, students, adults, businesses)
- Tracking of non-BMO clients for potential conversion
- Contact information management

### Loyalty Program
- Points earning and redemption
- Tier levels (Bronze, Silver, Gold, Platinum)
- Multiple reward categories
- Purchase history tracking

## Association Multiplicities

| Association | Multiplicity | Enforcement |
|-------------|--------------|-------------|
| BMOClient → Account | 1 to 0..* | Allows any number of accounts |
| BMOClient → LoyaltyMembership | 1 to 0..1 | Maximum one membership per client |
| LoyaltyProgram → Reward | 1 to 1..* | Minimum one reward required |
| LoyaltyMembership → Purchase | 1 to 0..* | Allows any number of purchases |
| Purchase → Reward | 0..* to 1 | Each purchase must have a reward |
| Account → BMOClient | 0..* to 1 | Each account must have an owner |

## Methods Implemented

Each class implements the following methods as required:

| Method | Description |
|--------|-------------|
| `add(Object)` | Creates/adds object to association with multiplicity validation |
| `remove(Object)` | Removes object from association with multiplicity validation |
| `list()` | Lists all objects participating in the association |

## How to Run

### Prerequisites
- Java JDK 8 or higher
- NetBeans IDE (or any Java IDE)

### Steps
1. Clone the repository
   ```bash
   git clone https://github.com/yourusername/BankApplicationSystem.git
   ```

2. Open the project in NetBeans
   - File → Open Project
   - Navigate to the cloned folder
   - Select `BankApplicationSystem`

3. Build and Run
   - Right-click project → Clean and Build
   - Right-click project → Run

### Expected Output
The demo will test all classes, associations, and multiplicity constraints, displaying success/error messages for each operation.

## Assignment Requirements Checklist

- [x] Implementation of all classes and associations
- [x] Each class includes all required attributes
- [x] Each class implements `add` and `remove` methods
- [x] Methods validate and enforce association multiplicities
- [x] Methods report errors when violations occur
- [x] Each class implements a `list` method
- [x] UML class diagram with all classes, attributes, methods
- [x] All associations with multiplicities and names

## Technologies Used

- Java 8+
- NetBeans IDE
- PlantUML (for UML diagrams)

## Author

Demi

## License

This project is for educational purposes as part of INFO-5100 coursework.
