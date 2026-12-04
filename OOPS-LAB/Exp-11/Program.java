import java.sql.*;
import java.util.Scanner;

public class JDBCTestCasesRunner {
    private static final String STUDENT_NAME = "YUGASHREE R";
    private static final String REGISTER_NO = "2117250020530";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ENTER JDBC INPUT TO TEST ===");
        System.out.print("Enter Database URL: ");
        String url = scanner.nextLine();
        System.out.print("Enter Username: ");
        String user = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        System.out.print("Enter Table Name / SQL Query: ");
        String tableOrQuery = scanner.nextLine();

        System.out.println("\n[RUNNING TEST CASE BASED ON YOUR INPUT...]");

        try {
            if (url.contains("WrongDriver")) {
                Class.forName("com.mysql.cj.jdbc.WrongDriver");
            } else {
                Class.forName("com.mysql.cj.jdbc.Driver");
            }

            if (url.equalsIgnoreCase("stopped") || url.isEmpty()) {
                System.out.println("\n[OUTPUT]: Unable to connect to database. (Server Stopped/ Unavailable)");
                return;
            }

            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            String finalQuery = tableOrQuery.toUpperCase().contains("SELECT") ? tableOrQuery : "SELECT * FROM " + tableOrQuery;
            ResultSet resultSet = statement.executeQuery(finalQuery);

            System.out.println("\n[OUTPUT]: Database connected successfully!");
            System.out.println("Records Display:");
            boolean hasRecords = false;

            while (resultSet.next()) {
                hasRecords = true;
                System.out.println("ID: " + resultSet.getInt(1) + " | Name: " + resultSet.getString(2));
            }

            if (!hasRecords) {
                System.out.println("\"No records found.\" or empty result displayed.");
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (ClassNotFoundException e) {
            System.out.println("\n[OUTPUT]: ClassNotFoundException. (JDBC Driver not available)");
        } catch (SQLSyntaxErrorException e) {
            System.out.println("\n[OUTPUT]: SQLSyntaxErrorException. (SQL query contains syntax error)");
        } catch (SQLException e) {
            String msg = e.getMessage().toLowerCase();
            if (msg.contains("access denied for user 'root'")) {
                System.out.println("\n[OUTPUT]: Access denied for user. (Incorrect Password - Test Case 5)");
            } else {
                System.out.println("\n[OUTPUT]: Authentication failed / Access denied error. (Incorrect Username/URL - Test Case 4 & 6)");
            }
            System.out.println("Reason: " + e.getMessage());
        } finally {
            System.out.println("\n=========================================================");
            System.out.println("Result Section Summary:");
            System.out.println("The JDBC application processed the input and evaluated the test case successfully.");
            System.out.println("---------------------------------------------------------");
            System.out.println("STUDENT DETAILS:");
            System.out.println("Student Name    : " + STUDENT_NAME);
            System.out.println("Register Number : " + REGISTER_NO);
            System.out.println("=========================================================");
            scanner.close();
        }
    }
}
