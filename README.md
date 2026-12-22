# dcit201-assignment1-java-22466365

Sharon Kwakye
22466365
https://github.com/Nsr-oma/dcit201-assignment1-java-22466365.git

## AI tool statement

TODO

---

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit (6000): true
Invalid deposit (-50): false
Invalid deposit (0): false
Withdraw with wrong PIN (200): false
Valid withdraw (500): true
Transfer Ama -> Kwame (1000): true
Withdraw larger than balance (99999): false
Withdraw exceeding daily limit (3600): false
Change PIN with wrong old PIN: false
Change PIN with valid old PIN: true
Caught invalid phone number: Phone number must be 10 digits starting with 0.
--- Final Wallet States ---
Ama Mensah (024****567): GHS 4500.00 | Transactions: 3
Kwame Boateng (055****543): GHS 1000.00 | Transactions: 1
PS C:\Users\USER\OneDrive\Documents\DCIT201-LAB1-22466365\dcit201-assignment1-java-22466365> 
```

### Answer

There is no `setBalance()` because every change to the balance must pass through `deposit`, `withdraw` or `transfer`, which validate the amount and, where the rules require it, the PIN and `DAILY_LIMIT`, and update `transactionCount`. A public setter would let outside code set a negative balance or create money without any of those checks. There is no `getPin()` because the PIN is the wallet's secret. If any class could read it, anyone could authorise withdrawals or transfers for the owner, and the PIN would no longer protect the wallet.

If `balance` were public, any code could write `wallet.balance -= 10000;`. That would skip the PIN check, the overdraft check and the daily limit, and `transactionCount` would not change, so the balance would no longer match the transaction history. Code could also assign an impossible value such as `-500.0` or `Double.NaN`, which would break comparisons and later transfers. Keeping `balance` private means the rules in my methods cannot be bypassed.

---

## Question 2: Inheritance (Transport Fares)

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
TODO
```

### Class hierarchy

```
TODO
```

### Compiler error

```
TODO
```

### Explanation

TODO

---

## Question 3: Polymorphism (Staff Payroll)

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
TODO
```

### Answer

TODO

---

## Question 4: Abstraction (Student Notification Service)

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
TODO
```

### Compiler error

```
TODO
```

### Answer

TODO
