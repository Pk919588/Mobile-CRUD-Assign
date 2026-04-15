package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertMobile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//1.Load Driver
			Class.forName("org.postgresql.Driver");
			
			//2. Create connection
			String url="jdbc:postgresql://localhost:5432/m2jdbc";
			String username="postgres";
			String password="root";
			
			Connection connection=DriverManager.getConnection(url, username, password);
			
			//3. Create Statement
			Statement statement=connection.createStatement();
			
			//4.SQL Query
			String query=
//			"insert into mobile values(1, 'vivo', 'grey',15999);";
//			"insert into mobile values(2, 'mi', 'red',12199);";
//			"insert into mobile values(3, 'sumsung', 'black',1999);";
//			"insert into mobile values(5, 'motorola', 'orange',19999);";
//			"insert into mobile values(4, 'vivo', 'grey',15999);";
//			"insert into mobile values(6, 'nokia', 'red',5999);";
//			"insert into mobile values(7, 'micromax', 'yellow',1599);";
			"insert into mobile values(8, 'lava', 'pink',1599.23);";
			
			//5.Execute query
			statement.execute(query);
			
			System.out.println("Inserting a data into mobile table");
			
			//6.Close Connection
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
