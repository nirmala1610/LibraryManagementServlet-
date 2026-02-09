package com.kce.boot.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.kce.boot.bean.AuthorBean;
import com.kce.boot.util.DButil;

public class AuthorDAO {

	public AuthorBean getAuthor(int authorCode) {
		Connection connection = DButil.getConnection();
		String query = "SELECT * FROM Author_Tbl WHERE Author_code=?";
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, authorCode);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				AuthorBean authorBean=new AuthorBean();
				authorBean.setAuthorCode(rs.getInt("Author_code"));
				authorBean.setAuthorName(rs.getString("Author_name"));
				authorBean.setContactNo(rs.getLong("Contact_no"));
				return authorBean;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return null; 	
	}
	
	public AuthorBean getAuthor(String authorName) {
		Connection connection = DButil.getConnection();
		String query = "SELECT * FROM Author_Tbl WHERE Author_name=?";
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, authorName);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				AuthorBean authorBean=new AuthorBean();
				authorBean.setAuthorCode(rs.getInt("Author_code"));
				authorBean.setAuthorName(rs.getString("Author_name"));
				authorBean.setContactNo(rs.getLong("Contact_no"));
				return authorBean;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return null; 	
	}

}
