package com.wipro.renewal.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	private static Connection con;

	private DBUtil() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "admin");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static Connection getDBConnection() {
		if (con == null) {
			new DBUtil();
		}
		return con;
	}
}
