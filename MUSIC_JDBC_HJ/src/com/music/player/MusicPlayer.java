package com.music.player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MusicPlayer {
	
	private List<Music> musicList; 
	
	public MusicPlayer(boolean change) {
		if(change) {
			musicList = new LinkedList<Music>();
		} else {
			musicList = new ArrayList<Music>(); 
		}
	}
	
	public void removeMusic(int idx) {
		musicList.remove(idx-1);
	}
	
	public Connection editMusic(
			Connection conn
			, String musicNo
			, String vocal
			, String title
			, String releasComp
			, String releasDate) throws Exception{
		conn.setAutoCommit(false);
		  if (releasComp != null || releasDate != null) {
		StringBuffer sb = new StringBuffer();
		sb.append(" UPDATE MUSIC_DETAIL SET RELEASE_COMP = ? , RELEASE_DATE = ? ");
		sb.append(" WHERE MUSIC_NO = ? ");
		PreparedStatement stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, releasComp);
		stmt.setObject(2, releasDate);
		stmt.setObject(3, musicNo);
		stmt.executeUpdate();
		  }
		  if (title != null) {  
		StringBuffer sb2 = new StringBuffer();
		sb2.append(" UPDATE MUSIC SET TITLE = ? ");
		sb2.append(" WHERE MUSIC_NO = ? ");
		PreparedStatement stmt2 = conn.prepareStatement(sb2.toString());
		stmt2.setObject(1, title);
		stmt2.setObject(2, musicNo);
		stmt2.executeUpdate();
		  }
		  if (vocal != null) {  
		StringBuffer sb3 = new StringBuffer();
		sb3.append(" UPDATE MUSIC SET TITLE = ? ");
		sb3.append(" WHERE MUSIC_NO = ? ");
		PreparedStatement stmt3 = conn.prepareStatement(sb3.toString());
		stmt3.setObject(1, title);
		stmt3.setObject(2, musicNo);
		stmt3.executeUpdate();
		  }
		return conn;
	}
			
	
	public Connection deleteMusic(
			Connection conn
			, String musicNo) throws Exception{
		conn.setAutoCommit(false);
		StringBuffer sb = new StringBuffer(); 
		sb.append("DELETE FROM MUSIC_DETAIL WHERE MUSIC_NO = (?)");
		PreparedStatement stmt = conn.prepareStatement(sb.toString());
		stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, musicNo);
		stmt.executeUpdate();
		sb = new StringBuffer(); 
		sb.append(" DELETE FROM MUSIC WHERE MUSIC_NO = (?) ");
		stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, musicNo);
		stmt.executeUpdate();
		return conn;
		
	}
		
	
	public Connection addMusic(
			Connection conn
			, String vocal
			, String title
			, String releasComp
			, String releasDate) throws Exception {
		conn.setAutoCommit(false);
		StringBuffer sb = new StringBuffer(); 
		sb.append(" INSERT INTO MUSIC (MUSIC_NO, TITLE, VOCAL)");
		sb.append(" VALUES (SEQ_MUSIC.NEXTVAL, ?, ?) ");
		PreparedStatement stmt = conn.prepareStatement(sb.toString());
		stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, title);
		stmt.setObject(2, vocal);
		stmt.executeUpdate();
		sb = new StringBuffer(); 
		sb.append("INSERT INTO MUSIC_DETAIL (MUSIC_DETAIL_NO, RELEASE_COMP, RELEASE_DATE, MUSIC_NO) ");
		sb.append("VALUES (SEQ_MUSIC_DETAIL.NEXTVAL, ? , ?, SEQ_MUSIC.CURRVAL)");
		stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, releasComp);
		stmt.setObject(2, releasDate);
		stmt.executeUpdate();
		return conn;
	}
	
	public List<Music> getMusicList(Connection conn) {
		try {
			Statement stmt = conn.createStatement();
			StringBuffer sb = new StringBuffer();
			sb.append("SELECT M.MUSIC_NO ");
			sb.append("		  , M.TITLE ");
			sb.append("		  , M.VOCAL ");
			sb.append("		  , D.RELEASE_COMP ");
			sb.append("		  , TO_CHAR(D.RELEASE_DATE, 'YYYY/MM/DD')  AS RELEASE_DATE ");
			sb.append("FROM MUSIC M ");
			sb.append("INNER JOIN MUSIC_DETAIL D ");
			sb.append("ON M.MUSIC_NO = D.MUSIC_NO ");
			sb.append("ORDER BY D.RELEASE_DATE DESC ");
			ResultSet rs = stmt.executeQuery(sb.toString());
			musicList.clear();
			while(rs.next()) {
				Music music = new Music(); 
				music.setMusicNo(rs.getString("MUSIC_NO"));
				music.setVocal(rs.getString("VOCAL"));
				music.setTitle(rs.getString("TITLE"));
				music.setReleasComp(rs.getString("RELEASE_COMP"));
				music.setReleasDate(rs.getString("RELEASE_DATE"));
				musicList.add(music);
			
			}	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return musicList; 
		
	}
}

