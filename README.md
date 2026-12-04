# Campus Shuttle Seat Booking

A beginner-friendly Java Swing desktop application for booking and cancelling campus shuttle seats.

## Features

- Select a shuttle route and departure time.
- Book a seat using a student's name.
- Prevent overbooking when all seats are occupied.
- Prevent the same student from booking twice on the same shuttle.
- Cancel a selected passenger's booking.
- Display booked seats, remaining seats, and the passenger list.
- Keep booking counts consistent by storing the passenger list inside the `Shuttle` class.

## Requirements

- Java JDK 8 or later
- VS Code with the Extension Pack for Java, IntelliJ IDEA, or another Java IDE

## Project structure

```text
Campus-Shuttle-Booking/
|
|-- src/
|   |-- Shuttle.java
|   |-- CampusShuttleBooking.java
|
|-- README.md
|-- .gitignore
```

## How to run

### Using VS Code

1. Install a JDK (Java 8 or later).
2. Install **Extension Pack for Java** in VS Code.
3. Extract or open the `Campus-Shuttle-Booking` folder in VS Code.
4. Open `src/CampusShuttleBooking.java`.
5. Click **Run** above the `main` method.

### Using the terminal

Open a terminal inside the project folder and run:

```bash
javac -d out src/Shuttle.java src/CampusShuttleBooking.java
java -cp out CampusShuttleBooking
```

## How the program works

### `Shuttle.java`

This is the model class. Each object represents one shuttle trip.

- `route` stores the route name.
- `departureTime` stores the departure time.
- `totalSeats` stores the capacity.
- `passengers` stores the students who booked seats.
- `bookSeat()` checks capacity and duplicate names before adding a passenger.
- `cancelSeat()` removes a passenger if found.
- `getRemainingSeats()` calculates `totalSeats - bookedSeats`.

The remaining seat count is calculated from the passenger list instead of being manually increased or decreased. This helps prevent count mismatches.

### `CampusShuttleBooking.java`

This class creates the Swing graphical interface.

- `JComboBox` lets the user select a shuttle.
- `JTextField` accepts the student's name.
- `JButton` starts booking or cancellation.
- `JList` displays passengers.
- `JLabel` displays seat counts.
- `refreshDisplay()` updates the labels and passenger list after every operation.

## Demonstration checklist

1. Select a route.
2. Enter a student name and click **Book My Seat**.
3. Check the confirmation message and remaining seat count.
4. Book all available seats.
5. Try another booking and confirm that the application displays **No seats available**.
6. Select a passenger and click **Cancel Selected Booking**.
7. Confirm that the remaining seat count increases.

## Customizing routes

Open `CampusShuttleBooking.java` and edit the sample shuttle objects in the constructor:

```java
shuttles.add(new Shuttle("Medchal - IARE", "08:30 AM", 5));
shuttles.add(new Shuttle("Dundigal - IARE", "09:00 AM", 4));
shuttles.add(new Shuttle("Kompally - IARE", "09:30 AM", 6));
```

Change the route, time, and seat capacity to match your project demonstration.

## Current project scope

This is a desktop demonstration project. Bookings are stored in memory, so they reset when the application is closed. A database can be added later for permanent storage.
