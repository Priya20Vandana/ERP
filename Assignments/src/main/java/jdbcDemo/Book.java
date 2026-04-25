package jdbcDemo;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Book extends Frame implements ActionListener {

    Button b1, b2, b3;
    TextArea ta;
    Connection con;

    public Book() {

        setLayout(new FlowLayout());

        b1 = new Button("Show Books");
        b2 = new Button("Show Authors");
        b3 = new Button("Show Publishers");

        ta = new TextArea(10, 40);

        add(b1);
        add(b2);
        add(b3);
        add(ta);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java_db", "root", "vandana");
        } catch(Exception e) {
            System.out.println(e);
        }

        setSize(500, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        try {
            Statement stmt = con.createStatement();
            ResultSet rs;

            ta.setText(""); // clear previous data

            if(ae.getSource() == b1) {
                rs = stmt.executeQuery("SELECT book_name FROM books");

                while(rs.next()) {
                    ta.append(rs.getString(1) + "\n");
                }
            }

            else if(ae.getSource() == b2) {
                rs = stmt.executeQuery("SELECT author_name FROM books");

                while(rs.next()) {
                    ta.append(rs.getString(1) + "\n");
                    
                    4
                }
            }

            else if(ae.getSource() == b3) {
                rs = stmt.executeQuery("SELECT publisher_name FROM books");

                while(rs.next()) {
                    ta.append(rs.getString(1) + "\n");
                }
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new Book();
    }
}