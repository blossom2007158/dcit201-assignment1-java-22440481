# DCIT201 Assignment 1 (Java)

- **Name:** Iibimiteeny Blossom Aliodi
- **Student ID:** 22440481
- **Repository:** https://github.com/blossom2007158/dcit201-assignment1-java-22440481

## Question 1: Encapsulation

### How to run

cd q1-encapsulation
javac *.java
java WalletTest


### Output

PASS | Deposit 10000 -> true
PASS | Deposit -50 -> false
PASS | Withdraw with wrong PIN -> false
PASS | Withdraw 500 -> true
PASS | Transfer 300 to Kofi -> true
PASS | Transfer to null -> false
PASS | Transfer to self -> false
PASS | Kofi withdraws more than balance -> false
PASS | Withdraw 4500 (breaks daily limit) -> false
PASS | Change PIN, wrong old PIN -> false
PASS | Change PIN, new PIN too short -> false
PASS | Change PIN -> true
PASS | Phone 12345 caught: Phone number must be 10 digits starting with 0
PASS | PIN 12a4 caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (020****543): GHS 300.00


### Why there is no setBalance() or getPin()
A setBalance() method would let other code set any amount and skip the wallet's rules. The balance should only move through deposit, withdraw and transfer. A getPin() method would expose the PIN, and no outside code needs it because the wallet checks it itself. If balance were public, someone could give themselves money or make the balance negative without a PIN, a limit check or a recorded transaction.

## Question 2: Inheritance

### How to run

cd q2-inheritance
javac *.java
java VehicleTest


### Output

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-1357-24 | Capacity: 33 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00


### Class hierarchy

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


### Overriding getRegistrationNumber() in Taxi

Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "TAXI"; }}
                  ^
  overridden method is final
1 error

This fails because Vehicle marks getRegistrationNumber() as final. A final method cannot be replaced by a subclass, so every vehicle returns its real registration number.

## Question 3: Polymorphism

### How to run

cd q3-polymorphism
javac *.java
java PayrollTest


### Output

S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Darko | Commission | GHS 3500.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 12700.00
10% bonus: GHS 450.00
15% bonus: GHS 675.00
Akosua Owusu is on a fixed amount.
Yaw Asante worked 170.0 hours.
Efua Darko sold goods worth GHS 30000.00.
Kwame Ofori is on a fixed amount.


### Compile-time and run-time polymorphism
Compile-time polymorphism is in the two calculateBonus methods. They share a name but take different parameters, and the compiler picks one based on the call. Run-time polymorphism is in the overridden calculatePay() and getRole() methods.

Each employee prints the correct role because Java looks at the actual object, not the array type, when it chooses which overridden method to run. An Intern stored in an Employee[] is still an Intern.

## Question 4: Abstraction

### How to run

cd q4-abstraction
javac *.java
java NotificationTest


### Output

SMS to 0241234567: Lectures start on Monday. (cost: GHS 0.05)
Email to ama@st.ug.edu.gh: Your exam timetable has been p... (cost: GHS 0.00)
Push to tok_abc123456: Assignment 1 is due soon. (cost: GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost: GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00


### Creating a Notification directly

NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error

Java does not allow an object of an abstract class. Notification is incomplete on its own because the channel, recipient check and cost are left to its subclasses.

### Why an abstract class and an interface
Notification is an abstract class because every channel shares the same fields and the same send() method. Schedulable is an interface because it only describes something a class can do. SMS and email can be scheduled, but push notifications cannot.