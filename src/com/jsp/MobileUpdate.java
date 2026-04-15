package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MobileUpdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//1.Load Driver
			Class.forName("org.postgresql.Driver");
			
			//2.Create Connection
			String url = "jdbc:postgresql://localhost:5432/m2jdbc";
            String username = "postgres";
            String password = "root";
            
            Connection connection = DriverManager.getConnection(url, username, password);
            
			
			//3.Create Statement
            Statement statement = connection.createStatement();
			
			//4.SQL Query
            String query=
//	        "update mobile set name='apple' where id=8;";
            "update mobile set name='appo' where id=1;";
			
			//5.Execute Query
//            statement.execute(query);
            int i=statement.executeUpdate(query);
            System.out.println(i);
			
			//6.close Connection
            statement.close();
            connection.close();
			System.out.println(connection);
			
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
