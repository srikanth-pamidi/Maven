package com.globalneochain.services.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.TimeZone;

public class App {

    public static void main(String[] args) {

        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

        String url = "jdbc:postgresql://localhost:5433/mydb";
        String user = "pamidisrikanth";
        String password = "**********"; 

        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            // 1. Load Driver
            Class.forName("org.postgresql.Driver");

            // 2. Create Connection
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to PostgreSQL");
            System.out.println("--------------------------------");

            // 3. Create Statement
            st = con.createStatement();

            // 4. Execute Query
            rs = st.executeQuery("SELECT empno, ename, job, sal FROM emp");
            
            System.out.printf("%-6s %-10s %-12s %-8s%n",
                    "EMPNO", "ENAME", "JOB", "SALARY");
            System.out.println("----------------------------------------");

            // 5. Print Result
            while (rs.next()) {
                System.out.println(
                    rs.getInt("empno") + " | " +
                    rs.getString("ename") + " | " +
                    rs.getString("job") + " | " +
                    rs.getBigDecimal("sal")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 6. Close Resources
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
