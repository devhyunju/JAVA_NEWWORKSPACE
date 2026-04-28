package com.music.player;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.music.jdbc.OracleConnection;

public class UserInterface {
	
	private Connection conn; 
	private Scanner scanner; 
	private MusicPlayer mp; 
	
	public UserInterface() {
		conn = OracleConnection.getConnection();
		scanner = new Scanner(System.in);
		mp = new MusicPlayer(false);
	}
	
	public void start() {
		while(true) {
			System.out.println("==============================");
			System.out.println("글로벌 뮤직타운에 오신 것을 환영합니다.");
			System.out.println("1>뮤직 등록");
			System.out.println("2>뮤직 조회");
			System.out.println("3>뮤직 삭제");
			System.out.println("4>뮤직 수정");
			
			String menu = scanner.nextLine();
			if ("1".equals(menu)) {
				addMusic(); 
			}
			if ("2".equals(menu)) {
				showMusic(); 
			}
			if ("3".equals(menu)) {
				deleteMusic();
			}
			if ("4".equals(menu)) {
				editMusic();
			}
			System.out.println();
		}
	}
		private void editMusic() {
		showMusic();
		String title = null;
		String vocal = null;
		String releasComp = null;
		String releasDate = null;
		
		try {System.out.println("==============================");
		System.out.println("수정하실 음악의 번호를 입력해주세요.");
		String musicNo = scanner.nextLine();
		System.out.println("수정하실 항목의 번호를 입력해주세요: 1. 제목 2. 가수 3. 발매사 4. 발매일");
		String menu = scanner.nextLine(); 
		if ("1".equals(menu)) {
			System.out.println("새로운 제목를 입력해주세요.");
			title = scanner.nextLine();
			
		} else if ("2".equals(menu)) {
			System.out.println("새로운 가수명 입력해주세요.");
			vocal = scanner.nextLine();
		} else if ("3".equals(menu)) {
			System.out.println("새로운 발매사를 입력해주세요.");
			releasComp = scanner.nextLine();
		} else if ("4".equals(menu)) {
			System.out.println("새로운 발매일을 입력해주세요.");
			releasDate = scanner.nextLine();
		}
		conn = mp.editMusic(conn, musicNo, vocal, title, releasComp, releasDate);
		System.out.println("수정하시겠습니까(y/n)?");
		String insertYN = scanner.nextLine();
		if ("y".equals(insertYN)) {
			conn.commit();
		} else {
			conn.rollback();
		}	
		} catch (Exception e) {
			e.printStackTrace();
			try {conn.rollback();} catch (Exception e1) {e1.printStackTrace();}
		}
	}
		
		
	

		private void deleteMusic() {
			showMusic();
				try {
					System.out.println("==============================");
					System.out.println("삭제하실 음악의 번호를 입력해주세요.");
					String musicNo = scanner.nextLine();
					conn = mp.deleteMusic(conn, musicNo);
					System.out.println("삭제하시겠습니까(y/n)?");
					String insertYN = scanner.nextLine();
					if ("y".equals(insertYN)) {
						conn.commit();
					} else {
						conn.rollback();
					}
				} catch (Exception e) {
					e.printStackTrace();
					try {conn.rollback();} catch (Exception e1) {e1.printStackTrace();}
				}
			}

		private void addMusic() {
			try {
				System.out.println("==============================");
				System.out.println("가수명?");
				String singer = scanner.nextLine();
				System.out.println("곡명?");
				String title = scanner.nextLine();
				System.out.println("발매사?");
				String releasComp = scanner.nextLine();
				System.out.println("발매일?");
				String releasDate = scanner.nextLine();
				conn = mp.addMusic(conn, singer, title, releasComp, releasDate);
				System.out.println("등록하시겠습니까(y/n)?");
				String insertYN = scanner.nextLine();
				if ("y".equals(insertYN)) {
					conn.commit();
				} else {
					conn.rollback();
				}
			} catch (Exception e) {
				e.printStackTrace();
				try {conn.rollback();} catch (Exception e1) {e1.printStackTrace();}
			}
		}
		private void showMusic() {
			System.out.println("==============================");
			List<Music> musicList = mp.getMusicList(conn);
			for(int i = 0 ; i < musicList.size() ; i++) {
				Music music = musicList.get(i);
				System.out.printf(
						"[%s] %s (%s, %s, %s)"
						, music.getMusicNo()
						, music.getTitle()
						, music.getVocal()
						, music.getReleasComp()
						, music.getReleasDate()
						);
				System.out.println();
			}
		}
	}

