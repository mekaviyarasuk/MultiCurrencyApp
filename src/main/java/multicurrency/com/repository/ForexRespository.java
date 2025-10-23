package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.BaseCurrencyResponse;

@Repository
public class ForexRespository {

	@Autowired
	MariaDBConnection dbConnection;
	
	public boolean insertBaseCurrencyResponse(BaseCurrencyResponse res) {
		Connection conn = dbConnection.getDbConnection();
		
		try {
			String sql = "insert into BaseCurrency_Res(basecurrency,status,request,response,created_date,"
					+ "updated_date) values ("
					+"?,?,?,?,NOW(),NOW())";
			
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, res.getBaseCurrency());
			ps.setString(2, res.getStatus());
			ps.setString(3, res.getRequest());
			ps.setString(4, res.getResponse());
			int rows = ps.executeUpdate();
	        System.out.println("rows--->"+rows);
	        return true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}

	public BaseCurrencyResponse getBaseCurrencyObj(String base) {
		BaseCurrencyResponse obj = null;
		try {
			Connection conn = dbConnection.getDbConnection();
			String sql = "select id,basecurrency,status,request,response,created_date,updated_date from basecurrency_res"
					+ " where basecurrency = ?";
			System.out.println("getBaseCurrencyObj sql--->"+sql);
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, base);
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				obj = new BaseCurrencyResponse();
				obj.setId(rs.getInt("id"));
				obj.setBaseCurrency(base);  
				obj.setRequest(rs.getString("request"));
				obj.setResponse(rs.getString("response"));
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return obj;
	}
	
	public BaseCurrencyResponse getCurrentDateBaseCurrencyObj(String base) {
		BaseCurrencyResponse obj = null;
		try {
			Connection conn = dbConnection.getDbConnection();
			String sql = "select id,basecurrency,status,request,response,created_date,updated_date from basecurrency_res"
					+ " where basecurrency = ? and date(created_date) = date(now())";
			System.out.println("sql--->"+sql);
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, base);
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				obj = new BaseCurrencyResponse();
				obj.setId(rs.getInt("id"));
				obj.setBaseCurrency(base);  
				obj.setRequest(rs.getString("request"));
				obj.setResponse(rs.getString("response"));
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		//System.out.println(obj.getResponse());
		return obj;
	}

	public void updateBaseCurrencyResponse(BaseCurrencyResponse baseCurrencyObj) {
		Connection conn = dbConnection.getDbConnection();
		String sql = "update basecurrency_res set response = ?,created_date = now(),updated_date = now() "
				+ " where id = ?  ";
		System.out.println("sql--->"+sql);
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setString(1, baseCurrencyObj.getResponse());
			ps.setInt(2, baseCurrencyObj.getId());
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
