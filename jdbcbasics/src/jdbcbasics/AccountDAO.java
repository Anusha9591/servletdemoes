package jdbcbasics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AccountDAO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection con=null;
		Statement stat=null;
		ResultSet rs=null;
		
		try {
		 con=DriverManager.getConnection("jdbc:mysql://localhost/mydb","root","root");
		stat=con.createStatement();
		rs=stat.executeQuery("select * from account");
		while(rs.next()) {
			int accno=rs.getInt(1);
			String lastname=rs.getString(2);
			String firstname=rs.getString(3);
			int balance=rs.getInt(4);
			System.out.println(accno+ "|" + lastname +"|"+ firstname+"|"+balance);
			
		}
		
		
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stat.close();
				con.close();
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
