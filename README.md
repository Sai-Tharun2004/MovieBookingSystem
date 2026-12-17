# CineSeat — Movie Booking System

An Eclipse Dynamic Web Project built with **Java 21, JSP, Servlet 4.0 (javax.servlet), JSTL, JDBC, MySQL, HTML, CSS and JavaScript**. Its organization follows the supplied Apartment Maintenance System project. Admin and user share the same login page; their roles determine which dashboard and endpoints they can access.

## What you need

- Eclipse IDE for Enterprise Java and Web Developers (with Web Tools Platform)
- JDK 21 (not only the JRE)
- Apache Tomcat **9** (not Tomcat 10/11, which use jakarta.servlet)
- MySQL 8 and MySQL Workbench
- JSTL and MySQL Connector/J are already included in WEB-INF/lib.

## 1. Create the database

1. Open MySQL Workbench and connect to your MySQL server.
2. Open and execute the complete file **database/schema.sql**.
3. Optional: on an empty catalog, execute **database/demo-data.sql** once to add three fictional movies, theaters, screens and upcoming shows. New shows are scheduled for the following day according to the database clock.
4. Verify: run `USE movie_booking_db; SHOW TABLES;`. You should see users, movies, theaters, screens, shows, bookings, booked_seats and reviews.

This is a separate database, not a migration or replacement of your Apartment Maintenance or older Movie Management project. The schema does not drop any existing tables. If an unrelated schema already exists under this database name, inspect it first or choose a different database name in both the SQL and DBConnection.java.

## 2. Import the project in Eclipse

1. Extract the ZIP; keep the MovieBookingSystem folder intact.
2. In Eclipse select **File > Import > General > Existing Projects into Workspace**.
3. Browse to the extracted parent folder, select MovieBookingSystem, click Finish.
4. Right-click the project > Properties > Project Facets: Java 21, Dynamic Web Module 4.0.
5. Under Properties > Targeted Runtimes, select **Apache Tomcat v9.0**.
6. In Window > Preferences > Java > Installed JREs, select your JDK 21. If Eclipse reports a missing Tomcat runtime, configure it in Window > Preferences > Server > Runtime Environments, then select it under Targeted Runtimes.
7. The supplied .project, .classpath and .settings files already describe the project and its web deployment. Do not create a separate Maven project.

## 3. Check the MySQL connection

Open: src/main/java/com/demo/util/DBConnection.java

The default local connection is:
- URL: `jdbc:mysql://localhost:3307/movie_booking_db`
- User: `root`
- Password: `root12`

If your MySQL listens on 3306 instead, change 3307 to 3306. Replace the user and password with your actual local MySQL credentials. MySQL's JDBC port is independent of Tomcat's HTTP port (for example 8080 or 7075).

If you see "No suitable driver" or a missing JDBC class, check the included `mysql-connector-j-9.7.0.jar` under src/main/webapp/WEB-INF/lib and the Web App Libraries in Eclipse. For a standalone Java Application launch, add that JAR using Properties > Java Build Path > Libraries > Classpath > Add JARs if it is not already visible.

## 4. Create the admin

Open src/main/java/com/demo/bootstrap/AdminBootstrap.java, right-click inside the editor, then **Run As > Java Application**.

Default local demonstration admin:
- Email: **admin@portal.com**
- Password: **Admin@123**

The bootstrap initializes the admin account with a PBKDF2 password hash. Running it again does not reset the account or promote a normal user. Do not use these well-known demo credentials on a public server. Change the values before using this project beyond local coursework.

Normal users register on the application registration page. Their role is always USER; no role selector is exposed.

## 5. Start the application

Right-click MovieBookingSystem > Run As > Run on Server > select Tomcat 9 > Finish.

Open:
- `http://localhost:8080/MovieBookingSystem/`
- If your configured Tomcat HTTP port is 7075: `http://localhost:7075/MovieBookingSystem/`

If changes are not visible, stop the server, run Project > Clean, then right-click the server > Clean / Publish and restart. If a JSP reports a missing generated class, stop and clean/publish Tomcat, verify the JSP exists under WEB-INF/views, then examine the **first** JSP compiler error in the console rather than the later ClassNotFoundException.

Do not navigate directly to WEB-INF/views or a .java file. Servlets forward requests to protected views.

## Admin workflow

1. Login using the demonstration admin.
2. Movies: add movie title, genre, language, duration, description and optional HTTPS poster URL. Edit or hide existing movies; hide is preferred to deleting because it preserves booking records.
3. Theaters: add name and location; edit or hide theaters.
4. Screens: add a screen to a theater, set its row count (1–12) and seats per row (1–20).
5. Shows: choose an active movie and screen, start date/time and ticket price. The ending time is calculated from the movie duration; overlapping shows on a screen are rejected.
6. Users: view customer information and each user's bookings.
7. Bookings: view customer, cinema, seat labels, amount and status.
8. Reviews: approve or reject customer reviews; approved reviews become visible on the movie details page.
9. Dashboard: see totals, upcoming shows, pending reviews and simulated revenue.

Hiding a movie/theater prevents new seat bookings but leaves existing confirmed tickets intact. Existing show ending times and seat layouts are not changed by catalog edits.

## User workflow

1. Register and log in.
2. Browse/search movies, select one, view theaters with future shows.
3. Select a theater and showtime, then choose 1–10 available seats.
4. Review the ticket total and confirm a **simulated payment**. No real payment gateway or card data is used.
5. Receive a booking confirmation with a printable ticket.
6. My bookings: view history and cancel your upcoming confirmed ticket. This releases its seats and records the cancellation; the simulated revenue excludes cancelled bookings.
7. After a confirmed show ends, write a 1–5 star review. Each booking permits one review. Reviews are pending until approved by admin. Cancelled tickets cannot be reviewed.

On-screen success and error notifications are provided; no external email or SMS service is used.

## Project structure

```
MovieBookingSystem/
  .project / .classpath / .settings/  Eclipse and Tomcat metadata
  database/
    schema.sql                Create tables and constraints
    demo-data.sql             Optional catalog examples
  src/main/java/com/demo/
    bootstrap/                Demo administrator setup
    controller/               Login, register, logout, user/admin servlets
    dao/                      Prepared SQL, JDBC CRUD, transactions
    exceptions/               Application validation exception
    filter/                   Authentication, authorization and CSRF checks
    model/                    User, Movie and Seat data models
    service/                  Application validation and business rules
    util/                     Database connection and password hashing
  src/main/webapp/
    css/style.css              Responsive dark cinema design
    js/app.js                  Interactive seat selection, totals, print
    WEB-INF/
      lib/                     MySQL Connector/J and JSTL JARs
      views/                   JSP pages protected from direct access
      web.xml                  Welcome page and session configuration
    index.jsp                  Redirect to login
    login.jsp / register.jsp   Convenience redirects
```

The layers follow MVC: browser request → authentication filter → servlet (controller) → service → DAO → JDBC/MySQL. The controller puts results into request attributes and forwards to JSP, which renders using EL and JSTL. JavaScript improves seat selection, but all important rules are checked again on the server.

## DB relationships

- User (1) → (many) Booking
- Movie (1) → (many) Show
- Theater (1) → (many) Screen
- Screen (1) → (many) Show
- Show (1) → (many) Booking
- Booking (1) → (many) BookedSeat
- Booking (1) → (0 or 1) Review

The booking transaction locks the selected show, validates price and availability server-side, writes the booking and booked seats, then commits. The unique (show_id, seat_label) constraint is a second layer of protection against double booking. Cancellation also occurs in a transaction.

SQL lookups and writes use prepared statements. User passwords are salted PBKDF2 hashes. Role checks and booking ownership are enforced server-side, session IDs are changed at login, POST forms use CSRF tokens, and user-controlled text is escaped in JSPs.

## Suggested manual test checklist (on your own Eclipse/MySQL installation)

- Register two user accounts; duplicate email is rejected.
- Verify normal users cannot access /admin or another user's ticket URL.
- Add an actual show from the admin dashboard; the user can see only active movies/theaters and future shows.
- Try adding overlapping shows on the same screen; it is rejected.
- Open seats in two user sessions; both select the same seat. Confirm one, then try the other. Only one ticket should be created.
- Cancel an upcoming booking and check its seats are available again; history still shows CANCELLED.
- Verify review cannot be submitted before the show ends (including via a direct POST or URL).
- After the show ends, write a review and verify it is not publicly visible before approval. Approve it using the admin, then check movie details.
- Verify logout and login redirection; user is not logged in after session invalidation.

For a fast classroom review demo, create a short-duration movie and schedule a show a few minutes in the future, book it before it starts, then wait for it to finish. Do not change the computer time or bypass the eligibility rule.

## Scope and limitations

This is a local educational app, not a production cinema platform. Payments and receipts are simulations. The seat map uses one ticket price per show and fixed-size screens. It does not implement real refunds, ticket scanning, email/SMS, seat-hold timers or show cancellation/rescheduling. For a production deployment, add HTTPS, secure external credential storage, auditing, rate limiting, stronger operational monitoring, a real payment provider, and test with the target MySQL/Tomcat environment.
