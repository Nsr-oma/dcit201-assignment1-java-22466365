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
Reg: GH-1234-21 | Capacity: 4
Fare for 10 km: GHS 20.0
Reg: GH-5678-21 | Capacity: 4 | A/C: Yes
Fare for 10 km: GHS 24.0
Reg: GH-9101-21 | Capacity: 12 | Route: Accra-Kumasi
Fare for 10 km: GHS 11.0
Reg: GH-1122-21 | Capacity: 40 | Company: Star Bus Company
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Compiler error

```
Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

### Explanation

The compiler rejects the override in `Taxi` because `getRegistrationNumber()` is declared `final` in `Vehicle`, and Java does not allow a `final` method to be overridden. A subclass can inherit and call it, but it cannot replace its behaviour. This matters because a registration number identifies one vehicle, so no subclass should be able to change how it is reported. The error is raised at compile time, so the mistake is caught before the program runs. To fix it, remove the overriding method from `Taxi`. If subclasses ever genuinely needed to customise it, `final` would have to be removed from `Vehicle`.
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
Reg: GH-1234-21 | Capacity: 4
Fare for 10 km: GHS 20.0
Reg: GH-5678-21 | Capacity: 4 | A/C: Yes
Fare for 10 km: GHS 24.0
Reg: GH-9101-21 | Capacity: 12 | Route: Accra-Kumasi
Fare for 10 km: GHS 11.0
Reg: GH-1122-21 | Capacity: 40 | Company: Star Bus Company
```

### Answer

**Compile-time polymorphism.** In my code, compile-time polymorphism appears in `[class and method name]`, where I wrote [how many] methods with the same name but [what differs between them]. The compiler decides which one to call by looking at [what it looks at]. For example, `[call 1 from PayrollTest]` uses the version with [describe], while `[call 2]` uses the version with [describe].

**Run-time polymorphism.** Run-time polymorphism appears where `[subclass names]` override `[method names]` from `Employee`. In `PayrollTest` I call these through an `Employee` reference, for example `[where it happens, such as the loop or totalPayroll]`. Java decides which version runs while the program is executing, based on [what it looks at].

**Why each employee prints the correct role.** The array is declared as `Employee[]`, so the declared type of each element is [type], but each slot holds an object of a different real class, such as [two examples]. When `toString()` calls `getRole()`, Java uses the [declared type / real type of the object] to choose the method (dynamic dispatch). That is why [one concrete example from your output, such as which role an Intern prints and which method supplies it].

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
