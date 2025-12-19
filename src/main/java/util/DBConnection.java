package util;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {

    public static final String url = "jdbc:postgresql://ep-small-waterfall-ahhlfmdj-pooler.c-3.us-east-1.aws.neon.tech:5432/neondb" +
            "?sslmode=require&connectTimeout=10&socketTimeout=30";
    public static final String userName = "neondb_owner";
    public static final String password = "npg_ujPhmTeof86y";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, userName, password);
    }
}

