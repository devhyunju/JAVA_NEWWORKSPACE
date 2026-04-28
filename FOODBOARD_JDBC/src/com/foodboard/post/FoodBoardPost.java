package com.foodboard.post;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FoodBoardPost {
	private List<FoodBoard> fblist; 
	
	public FoodBoardPost(boolean change) {
		if(change) {
			fblist = new LinkedList<FoodBoard>();
		}	else {
			fblist = new ArrayList<FoodBoard>();
		}
	}
	public Connection addPost(
			Connection conn
			, String title
			, String writer
			, int region1
			, int region2
			, int star
			, String content
			, String img ) throws Exception{
		conn.setAutoCommit(false);
		StringBuffer sb = new StringBuffer();
		sb.append(" INSERT INTO FOODBOARD (POST_NO, TITLE, WRITER, REGION_1, REGION_2) ");
		sb.append(" VALUES (SEQ_FOODBOARD.NEXTVAL, ?, ?, ?, ?) ");
		PreparedStatement stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, title);
		stmt.setObject(2, writer);
		stmt.setObject(3, region1);
		stmt.setObject(4, region2);
		stmt.executeUpdate();
		sb = new StringBuffer();
		sb.append(" INSERT INTO FOODBOARD_DETAIL (POST_DETAIL_NO, STAR_RATING, CONTENT, IMG_PATH, POST_NO) ");
		sb.append(" VALUES (SEQ_FOODBOARD_DETAIL.NEXTVAL, ?, ?, ?, SEQ_FOODBOARD.CURRVAL) ");
		stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, star);
		stmt.setObject(2, content);
		stmt.setObject(3, img);
		stmt.executeUpdate();
		return conn;
		
	}
	
	public List<FoodBoard> getFoodBoardList(Connection conn){
		try {
			Statement stmt = conn.createStatement();
			StringBuffer sb = new StringBuffer(); 
			sb.append(" SELECT F.POST_NO ");
			sb.append(" 	   , F.TITLE ");
			sb.append(" 	   , F.WRITER ");
			sb.append(" 	   , F.REGION_1 ");
			sb.append(" 	   , F.REGION_2 ");
			sb.append("        , R1.REGION_NAME AS R1_NAME");
			sb.append("        , R2.REGION_NAME AS R2_NAME");
			sb.append(" 	   , D.STAR_RATING ");
			sb.append(" 	   , D.CONTENT ");
			sb.append(" 	   , D.IMG_PATH ");
			sb.append(" FROM FOODBOARD F ");
			sb.append(" INNER JOIN FOODBOARD_DETAIL D ");
			sb.append(" ON F.POST_NO = D.POST_NO ");
			sb.append(" INNER JOIN REGION_MASTER R1 ON F.REGION_1 = R1.REGION_ID ");
			sb.append(" INNER JOIN REGION_MASTER R2 ON F.REGION_2 = R2.REGION_ID ");
			sb.append(" ORDER BY F.POST_NO DESC ");
			ResultSet rs = stmt.executeQuery(sb.toString());
			fblist.clear();
			while(rs.next()) {
				FoodBoard foodboard = new FoodBoard();
				foodboard.setPostNo(rs.getInt("POST_NO"));
				foodboard.setTitle(rs.getString("TITLE"));
				foodboard.setWriter(rs.getString("WRITER"));
				foodboard.setRegion1Name(rs.getString("R1_NAME"));
				foodboard.setRegion2Name(rs.getString("R2_NAME"));
				foodboard.setStar(rs.getInt("STAR_RATING"));
				foodboard.setContent(rs.getString("CONTENT"));
				foodboard.setImg(rs.getString("IMG_PATH"));
				fblist.add(foodboard);
			}	
		} catch ( Exception e) {
			e.printStackTrace();
		}
		return fblist;
	}
	
}
