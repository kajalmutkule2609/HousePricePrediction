package org.techhub.repository;

import java.io.FileInputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import org.apache.log4j.ConsoleAppender;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.SimpleLayout;

public class DBConfig {
	private static DBConfig db;
	private static Connection conn;
	private static PreparedStatement stmt;
	private static ResultSet rs;
	private static CallableStatement cstmt;
	private static Logger logger = Logger.getLogger(DBConfig.class);
	static {
		SimpleLayout layout = new SimpleLayout();
		ConsoleAppender appender = new ConsoleAppender(layout);
		logger.addAppender(appender);
		logger.setLevel(Level.DEBUG);
	}

	private DBConfig() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Properties props = new Properties();
			FileInputStream inputStream = new FileInputStream("src/main/resources/dbconfig.properties");
			props.load(inputStream);
			String url = props.getProperty("url");
			String username = props.getProperty("username");
			String password = props.getProperty("password");

			conn = DriverManager.getConnection(url, username, password);
			if (conn != null) {
				logger.info("Database Connected Successfully ..");
			} else {
				logger.info("Database Connection Failed !!");
			}
		} catch (Exception ex) {
			System.out.println("Error: " + ex.getMessage());
		}
	}

	public static synchronized DBConfig getInstance() {
		if (db == null) {
			db = new DBConfig();
		}
		return db;
	}

	public static Connection getConn() {
		return conn;
	}

	public static PreparedStatement getStatement() {
		return stmt;
	}

	public static ResultSet getResult() {
		return rs;
	}

	public static CallableStatement getCallStatement() {
		return cstmt;
	}
}
//    public static void main(String[] args) {
//        DBConfig d = DBConfig.getInstance();
//        if (conn != null) {
//            System.out.println("Database connected");
//        } else {
//            System.out.println("Database not connected");
//        }
//    }
//}
