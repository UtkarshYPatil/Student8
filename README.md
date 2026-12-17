# Student 8 - FSD-II Practical Exam

## Program 1 (E02): Create a Student Table and Insert a Record

Folder: `Student8_P1`

Create a Java JDBC program that creates a Student table in MySQL with student_id (primary key), roll_no, student_name, course, semester and city. Accept one student's details from the console and insert the record using PreparedStatement. Validate mandatory fields and display the number of rows inserted. If the table already exists, handle the situation gracefully.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.

## Program 2 (H08): Role-Based Student and Faculty Portal Using HttpSession

Folder: `Student8_P2`

Develop a role-based portal using JSP and Servlets with predefined accounts: admin/admin123, student/student123 and faculty/faculty123. Authenticate users in LoginServlet and store username and role in HttpSession. Route users to role-specific dashboards: Admin—manage students, manage faculty and view reports; Student—view profile, marks and attendance; Faculty—view students, enter marks and view timetable. Protect each dashboard against unauthorised role access, display the logged-in user's details and implement logout using session invalidation.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).
