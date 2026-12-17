# CineSeat - Movie Booking System

CineSeat is a Java full-stack web application that allows customers to browse movies, choose theaters and showtimes, reserve available seats, and manage their bookings. Administrators manage the movie catalog, cinema schedules, users, bookings, and movie reviews.

## Features

### User Module

- Register and log in through a common authentication page.
- Browse and search movies by title, genre, or language.
- Select a theater, showtime, and available seats.
- Confirm bookings using simulated payments and print tickets.
- View booking history and cancel upcoming bookings.
- Submit ratings and reviews after a confirmed show ends.

### Admin Module

- Manage movies, theaters, and their visibility.
- Configure cinema screens and seating layouts.
- Schedule shows and assign ticket prices.
- View registered users and their booking history.
- Approve or reject customer reviews.
- Monitor booking totals and simulated revenue through the dashboard.

## Technologies Used

| Category | Technologies |
| --- | --- |
| Frontend | HTML5, CSS3, JavaScript, JSP, JSTL |
| Backend | Core Java 21, Servlets, JDBC |
| Database | MySQL 8 |
| Server | Apache Tomcat 9 |
| Development Tools | Eclipse IDE, MySQL Workbench, Git |

## Application Workflow

```text
User Registration / Login
        |
        v
Browse Movies > Theater > Showtime > Seats
        |
        v
Simulated Payment > Booking Confirmation
        |
        v
Booking History > Cancellation / Post-Show Review
```

The administrator manages movies, theaters, screens, and show schedules before customers can reserve seats.

## Project Architecture

The project follows a layered MVC architecture.

```text
Browser > Authentication Filter > Servlet Controller
                                      |
                                      v
                               Service Layer
                                      |
                                      v
                                  DAO Layer
                                      |
                                      v
                                   MySQL
```

Servlet controllers forward results to JSP views using request attributes. The service layer handles validation and business logic, while the DAO layer manages database operations using JDBC.

## Project Structure

```text
MovieBookingSystem/
|-- database/
|   |-- schema.sql
|   `-- demo-data.sql
|-- src/main/java/com/demo/
|   |-- bootstrap/
|   |-- controller/
|   |-- dao/
|   |-- exceptions/
|   |-- filter/
|   |-- model/
|   |-- service/
|   `-- util/
|-- src/main/webapp/
|   |-- css/
|   |-- js/
|   |-- WEB-INF/
|   |   |-- lib/
|   |   |-- views/
|   |   `-- web.xml
|   `-- index.jsp
|-- README.md
`-- TESTING.md
```

## Database Design

The application uses eight related MySQL tables:

| Table | Purpose |
| --- | --- |
| users | User and administrator accounts |
| movies | Movie information |
| theaters | Cinema locations |
| screens | Screen and seating configurations |
| shows | Movie schedules and ticket prices |
| bookings | Booking history and status |
| booked_seats | Reserved seats for each show |
| reviews | Ratings, reviews, and moderation status |

## Security and Business Rules

- Salted PBKDF2 password hashing.
- Role-based access control and booking ownership checks.
- Prepared SQL statements and CSRF protection.
- Transaction-based booking and cancellation.
- Unique show/seat constraints to prevent double booking.
- Prevention of overlapping shows on the same screen.
- Review eligibility restricted to completed, confirmed bookings.

## Installation and Setup

### Prerequisites

- JDK 21
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- MySQL 8 and MySQL Workbench

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/Sai-Tharun2004/MovieBookingSystem.git
   ```

2. Execute `database/schema.sql` in MySQL Workbench. Optionally run `database/demo-data.sql` once on an empty catalog.
3. Import the project into Eclipse using **File > Import > General > Existing Projects into Workspace**.
4. Configure Java 21 and Apache Tomcat 9 under the project properties.
5. Configure the local MySQL connection in `src/main/java/com/demo/util/DBConnection.java`. The database name is `movie_booking_db`. Use your server's actual MySQL port and local credentials. Never commit real passwords; keep them outside version control.
6. Run `AdminBootstrap.java` as a Java Application to initialize the local demonstration administrator. Change demonstration credentials before any public deployment.
7. Right-click the project and select **Run As > Run on Server**.

Open the application at:

```text
http://localhost:8080/MovieBookingSystem/
```

Use your configured Tomcat HTTP port if different. JSTL and MySQL Connector/J are included in the project.

## Testing

Java, JSP compilation, JavaScript syntax, and Tomcat deployment smoke checks were completed. Full database-backed workflows should be verified on the target MySQL installation. See [TESTING.md](TESTING.md) for details.

## Future Enhancements

- Real payment gateway integration
- Email and SMS booking notifications
- QR-based ticket verification
- Temporary seat reservations during checkout

## Project Scope

This project is developed for educational purposes and portfolio demonstration. Payment processing and receipts are simulations. It is not intended for production use without additional security and integration work.
