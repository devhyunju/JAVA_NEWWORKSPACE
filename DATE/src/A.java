import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class A {
	void a() {
		 ZoneId seoulZone = ZoneId.of("Asia/Seoul");
		  //OS 시각을 가져옴. DB 시각 기준으로 씀. 
		  System.out.println(seoulZone);
	}
	
	void a2() {
		
		//모든 Zone Id 가져오기
		Set<String> zoneIds = ZoneId.getAvailableZoneIds();
		
		//정렬을 위해 리스트로 변환 
		List<String> sortedZones = new ArrayList<>(zoneIds);
		
		//출력
		System.out.println(sortedZones);
		
	}
	
	void a3() {
		ZoneId seoulZone = ZoneId.of("America/New_York");
		LocalTime now = LocalTime.now(seoulZone);
		System.out.println(now);
		
	}
	void a4() {
		LocalDate d = LocalDate.of(2026, 1, 17);
		d = d.plusDays(1);
		System.out.println(d);
	}
	void a5() {
		LocalTime t = LocalTime.of(12, 30, 40);
		System.out.println(t);
	}
	
	void a6() {
		LocalDateTime dt = LocalDateTime.now();
		System.out.println(dt);
	}
	
	void a7() {
		ZonedDateTime zdt = ZonedDateTime.now(ZoneId.of("Asia/Seoul"));
		ZoneOffset zo = zdt.getOffset();
		System.out.println(zo);
	}
	void a8() {
		ZonedDateTime szdt = ZonedDateTime.now(ZoneId.of("Asia/Seoul"));
		ZonedDateTime nzdt = szdt.withZoneSameInstant(ZoneId.of("America/New_York"));
		System.out.println(szdt);
		System.out.println(nzdt);
	}
	void a9() {
		LocalDate start = LocalDate.of(2026, 1, 1);
		LocalDate end = LocalDate.of(2026, 12, 1);
		long businessDays = start.datesUntil(end)
				.filter(date -> {
									DayOfWeek day = date.getDayOfWeek();
									return day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY;
				})
				.count();
		System.out.println("평일 수:" + businessDays);
				
	}
	void a10() {
		LocalDateTime dateTime = LocalDateTime.now(); 
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd a hh:mm:ss");
		String formatted = dateTime.format(formatter);
		System.out.println(formatted);
	}
}


