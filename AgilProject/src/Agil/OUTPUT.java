package Agil;
import java.io.*;

public class OUTPUT{ 
public  OUTPUT (int date,  String floor,  String roomType, String time, int price ) throws Exception {
	

	FileWriter outfile = new FileWriter("output1.txt");
	
	outfile.write("Student Accommodation Recipet\n");
	outfile.write("---------------------------\n");
	outfile.write("Date"+ date + "\n");
	outfile.write("Floor "+  floor+ "\n");
	outfile.write("Room Type :" + roomType +"\n");
	outfile.write("Checkout Time" + time + "\n");
	outfile.write("Total Price € " + price + "\n");
	outfile.write("---------------------------\n");
	outfile.write("Thank you for booking!\n");
	
	outfile.close();
}
}
