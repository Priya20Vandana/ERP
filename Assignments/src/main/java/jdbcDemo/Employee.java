package jdbcDemo;

import java.sql.*;
import java.util.Scanner;

public class Employee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

            while(true) {

                System.out.println("\n1.Insert Employee");
                System.out.println("2.Update Employee");
                System.out.println("3.Delete Employee");
                System.out.println("4.View Employee");
                System.out.println("5.View All Employees");
                System.out.println("6.Top 10 Highest Salary");
                System.out.println("7.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch(ch) {

                case 1: // INSERT
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    int sal = sc.nextInt();

                    PreparedStatement ps1 = con.prepareStatement(
                        "INSERT INTO employee VALUES(?,?,?)");

                    ps1.setInt(1, id);
                    ps1.setString(2, name);
                    ps1.setInt(3, sal);

                    ps1.executeUpdate();
                    System.out.println("Employee inserted!");
                    break;

                case 2: // UPDATE
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter new salary: ");
                    int nsal = sc.nextInt();

                    PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE employee SET salary=? WHERE emp_id=?");

                    ps2.setInt(1, nsal);
                    ps2.setInt(2, uid);

                    ps2.executeUpdate();
                    System.out.println("Employee updated!");
                    break;

                case 3: // DELETE
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();

                    PreparedStatement ps3 = con.prepareStatement(
                        "DELETE FROM employee WHERE emp_id=?");

                    ps3.setInt(1, did);

                    ps3.executeUpdate();
                    System.out.println("Employee deleted!");
                    break;

                case 4: // VIEW ONE
                    System.out.print("Enter ID: ");
                    int vid = sc.nextInt();

                    PreparedStatement ps4 = con.prepareStatement(
                        "SELECT * FROM employee WHERE emp_id=?");

                    ps4.setInt(1, vid);

                    ResultSet rs1 = ps4.executeQuery();

                    while(rs1.next()) {
                        System.out.println("ID     : " + rs1.getInt(1));
                        System.out.println("Name   : " + rs1.getString(2));
                        System.out.println("Salary : " + rs1.getInt(3));
                    }
                    break;

                case 5: // VIEW ALL
                    Statement stmt = con.createStatement();
                    ResultSet rs2 = stmt.executeQuery("SELECT * FROM employee");

                    while(rs2.next()) {
                        System.out.println("\nID     : " + rs2.getInt(1));
                        System.out.println("Name   : " + rs2.getString(2));
                        System.out.println("Salary : " + rs2.getInt(3));
                    }
                    break;

                case 6: // TOP 10 SALARY
                    Statement stmt2 = con.createStatement();
                    ResultSet rs3 = stmt2.executeQuery(
                        "SELECT * FROM employee ORDER BY salary DESC LIMIT 10");

                    while(rs3.next()) {
                        System.out.println("\nID     : " + rs3.getInt(1));
                        System.out.println("Name   : " + rs3.getString(2));
                        System.out.println("Salary : " + rs3.getInt(3));
                    }
                    break;

                case 7:
                    System.exit(0);
                }
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}