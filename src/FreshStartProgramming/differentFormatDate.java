package FreshStartProgramming;

import java.text.SimpleDateFormat;
import java.util.Date;

public class differentFormatDate {

	public static void main(String[] args) {

	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	
	Date d = new Date();
	
String formatted =	sdf.format(d);
	
System.out.println(formatted);
	


	}

}
