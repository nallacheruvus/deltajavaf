package com.sat.dbut;

import java.sql.Connection;
import java.sql.DriverManager;

public interface DbConsts {
		public String className="com.mysql.cj.jdbc.Driver";
		public String username="root";
		public String password="admin";
		public String dbConn="jdbc:mysql://localhost:3306/deltajavad";
		public String queryBooks="select * from bookstab";
}
