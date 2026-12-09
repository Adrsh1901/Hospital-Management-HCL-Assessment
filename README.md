# Hospital Appointment Management

A small Java console project for the hospital front desk. It keeps a fixed list of doctors and patients in memory, lets staff book or cancel appointments, and calculates a few useful totals.

## Run it

You need JDK 21 or newer. From this folder:

```text
javac *.java
java Main
```

The files are kept together in one folder and use Java's default package, so no extra project setup is needed.

The data resets when the program exits. Appointments entered during a run get IDs starting at 5001.

## Included data

| ID | Doctor | Specialization | Fee (Rs.) |
|---:|---|---|---:|
| 101 | Dr. Amit | Cardiologist | 800 |
| 102 | Dr. Priya | Dermatologist | 600 |
| 103 | Dr. Rahul | Neurologist | 1000 |
| 104 | Dr. Neha | Dentist | 500 |
| 105 | Dr. Karan | Orthopedic | 700 |

Patient IDs are 201 Rahul Sharma, 202 Asha Patel, 203 Vikram Singh, and 204 Meera Nair. These are sample records for trying the menu.

## Menu

1. Display doctors, filter fees above Rs.600, and sort by fee
2. Find doctors by specialization
3. Find a patient by ID
4. Book an appointment and calculate the fee from the doctor record
5. List appointments
6. Find an appointment by ID
7. Cancel an appointment
8. Show appointments scheduled for today
9. Generate appointment and revenue statistics
10. Generate the same report using two asynchronous calculations
11. Exit

The system checks IDs before booking and prevents two active appointments for the same doctor at the same date and time. A cancelled appointment does not count toward revenue and its time slot can be booked again.

## Java features used

Records, a sealed appointment status, a switch expression with pattern matching, `Optional`, `LocalDate` and `LocalTime`, lambdas, method references, `List.of`, `Map` and stream collectors, predicates and function interfaces, and `CompletableFuture` with an executor service.

## Files

- `Main.java` shows the menu and sends each choice to the right class.
- `DoctorService.java` and `PatientService.java` handle doctor and patient searches.
- `AppointmentService.java` handles booking, searching, listing, and cancelling.
- `ReportService.java` calculates and prints the reports.
- `HospitalData.java` stores the sample records and current appointments.
- `ConsoleInput.java` handles keyboard input and checks dates and numbers.
- `Doctor.java`, `Patient.java`, `Appointment.java`, and `AppointmentStatus.java` hold the data types.
- `HospitalStats.java` holds the report totals.
