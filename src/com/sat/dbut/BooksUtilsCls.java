package com.sat.dbut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sat.recs.Books;

public class BooksUtilsCls implements DbConsts {
	static Connection conn=null;
	static {
		try {
			Class.forName(className);
			conn=DriverManager.getConnection(dbConn, username, password);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Books> retBooks(){
		List<Books> lb=new ArrayList<Books>();
		try {
			Statement st=conn.createStatement();
			var rs=st.executeQuery(queryBooks);
			while(rs.next()) {
				var b=new Books(rs.getInt(1), rs.getString(2), rs.getString(3));
				lb.add(b);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lb;
	}
	
	
}
