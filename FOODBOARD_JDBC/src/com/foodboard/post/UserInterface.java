package com.foodboard.post;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.foodboard.jdbc.OracleConnection;

public class UserInterface {
	private Connection conn; 
	private Scanner scanner; 
	private FoodBoard fb; 
	private FoodBoardPost fbp;
	private String loginId = null; //아이디 기억 
	
	public UserInterface() {
		conn = OracleConnection.getConnection();
		scanner = new Scanner(System.in);
		fbp = new FoodBoardPost(false);
	}
	
	public void login() {
		this.loginId = "익명";
		System.out.println(loginId + "님 환영합니다!");
	}
	
	public void start() {
		login();
		while (true) {
		System.out.println("===========================");
		System.out.println("맛집 게시판에 오신 것을 환영합니다");
		System.out.println("1>맛집 등록");
		System.out.println("2>맛집 조회");
		String menu = scanner.nextLine();
		if("1".equals(menu)) {
			addPost();
		}
		if ("2".equals(menu)) {
			showPost();
		}
		System.out.println();
		}
	}
	
		
	
	private void addPost() {
		try {
			System.out.println("게시글 제목을 입력해주세요.");
			String title = scanner.nextLine(); 
			int[] regions = showRegionList(); 
			int r1 = regions[0];
			int r2 = regions[1]; 
			System.out.println("별점을 입력해주세요.");
			int star = Integer.parseInt(scanner.nextLine());
			System.out.println("내용을 입력해주세요.");
			String content = scanner.nextLine();
			System.out.println("이미지를 첨부해주세요.");
			String img = scanner.nextLine();
			fbp.addPost(conn, title, this.loginId, r1, r2, star, content, img);
			System.out.println("등록하시겠습니까(y/n)?");
			String insertYN = scanner.nextLine();
			if("y".equals(insertYN)) {
				conn.commit();
				System.out.println("등록 성공");
			} else {
				conn.rollback();
			System.out.println("취소되었습니다.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			try {conn.rollback();				
			} catch (Exception e2) {e2.printStackTrace();}
		}
	}
	private void showPost() {
		System.out.println("==============================");
		List<FoodBoard> foodBoardList = fbp.getFoodBoardList(conn);
		for(int i = 0 ; i < foodBoardList.size() ; i++ ) {
			FoodBoard foodboard = foodBoardList.get(i);
			System.out.printf("[%s | %s] %s (%s) \n %d %s"
					,foodboard.getPostNo()
					,foodboard.getRegion2Name()
					,foodboard.getTitle()
					,foodboard.getWriter()
					,foodboard.getStar()
					,foodboard.getContent()
					);
			System.out.println();
		}
	}
	private int[] showRegionList() throws SQLException {
		System.out.println("---지방 번호를 선택하세요---");
		String sql1 = " SELECT REGION_ID, REGION_NAME FROM REGION_MASTER WHERE PARENT_ID IS NULL ORDER BY REGION_ID ";
		java.sql.Statement stmt = conn.createStatement();
		java.sql.ResultSet rs1 = stmt.executeQuery(sql1);
		
		while(rs1.next()) {
			System.out.println(rs1.getInt("REGION_ID") + "." + rs1.getString("REGION_NAME") + " ");
		}
		System.out.println("\n번호 입력");
		int r1 = Integer.parseInt(scanner.nextLine());
		
		System.out.println("---상세 지역을 선택하세요.---");
		String sql2 = " SELECT REGION_ID, REGION_NAME FROM REGION_MASTER WHERE PARENT_ID = " + r1;
		java.sql.ResultSet rs2 = stmt.executeQuery(sql2);
		
		while(rs2.next()) {
			System.out.println(rs2.getInt("REGION_ID") + "." + rs2.getString("REGION_NAME") + " ");
		} System.out.println("\n번호 입력");
		int r2 = Integer.parseInt(scanner.nextLine());
		return new int[] {r1, r2};
		
	}
	
}

