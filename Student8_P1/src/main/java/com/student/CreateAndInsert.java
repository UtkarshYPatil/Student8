package com.student;

import com.student.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;

public class CreateAndInsert {

    // IF NOT EXISTS: running the program twice does not fail
    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS student ("
            + "student_id INT AUTO_INCREMENT PRIMARY KEY, "
            + "roll_no VARCHAR(20) NOT NULL UNIQUE, "
            + "student_name VARCHAR(100) NOT NULL, "
            + "course VARCHAR(50) NOT NULL, "
            + "semester INT NOT NULL, "
            + "city VARCHAR(50) NOT NULL)";

    private static final String INSERT = "INSERT INTO student (roll_no, student_name, course, semester, city) VALUES (?, ?, ?, ?, ?)";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DBConnection.getConnection()) {
            try (Statement st = con.createStatement()) {
                st.executeUpdate(CREATE_TABLE);
                System.out.println("Student table is ready.");
            }

            System.out.println("\nEnter student details");
            String rollNo = read(sc, "Roll No   : ");
            String name = read(sc, "Name      : ");
            String course = read(sc, "Course    : ");
            int semester = readSemester(sc);
            String city = read(sc, "City      : ");

            try (PreparedStatement ps = con.prepareStatement(INSERT)) {
                ps.setString(1, rollNo);
                ps.setString(2, name);
                ps.setString(3, course);
                ps.setInt(4, semester);
                ps.setString(5, city);
                int rows = ps.executeUpdate();
                System.out.println(rows + " row(s) inserted.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("A student with this roll number already exists.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // keeps asking until the user types something (mandatory field)
    private static String read(Scanner sc, String label) {
        while (true) {
            System.out.print(label);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field is required.");
        }
    }

    private static int readSemester(Scanner sc) {
        while (true) {
            String value = read(sc, "Semester  : ");
            try {
                int sem = Integer.parseInt(value);
                if (sem >= 1 && sem <= 8) return sem;
            } catch (NumberFormatException ignored) {
                // falls through to the message below
            }
            System.out.println("Semester must be a number from 1 to 8.");
        }
    }
}
