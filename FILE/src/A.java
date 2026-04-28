import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class A {
		void a() {
			FileWriter fw = null; 
			try {
				fw = new FileWriter("output.txt");
				fw.write("Hello, world!");
				fw.flush();
				} catch(Exception e) {
					e.printStackTrace();
				} finally {
					try {
						fw.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
		}
		
		void a2() {
			try(FileReader reader = new FileReader("output.txt")){
				int ch; 
				while ((ch = reader.read()) != -1) {
					System.out.println((char) ch);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		void a3() {
			try(
					FileReader fr = new FileReader("output.txt");
					BufferedReader br = new BufferedReader(fr)
							){
				String line; 
				int lineNumber = 1; 
				while ((line = br.readLine()) != null) {
					System.out.printf("%d: %s%n", lineNumber++, line);
				}
			}catch (Exception e) {
				e.printStackTrace(); 
				
			}
		}
		
		public static void copyBinaryFile(String sourcefile, String destFile) {
			System.out.println("===바이너리 파일 복사===");
			
			try (
					BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourcefile), 8192);
					BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destFile), 8192)
				){
				byte[] buffer = new byte[8192];
				int bytesRead; 
				while ((bytesRead = bis.read(buffer)) != -1) {
					bos.write(buffer, 0, bytesRead);
				}
				System.out.println("바이너리 파일 복사 완료");
			} catch (IOException e) {
				e.printStackTrace();
				}
			}
				void a4() {
					Path p = Paths.get("C:/temp/file.txt");
					String str = p.getFileName().toString();
					System.out.println(str);
					
				}
				void a5() {
					try {
						Path p = Paths.get("C:/a");
						Files.createDirectory(p);
					} catch (IOException e) {
						e.printStackTrace();
						
					}
				}

}


		

