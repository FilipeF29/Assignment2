/*
 * Class: CMSC203 
 * Instructor:
 * Description: (Give a brief description for each Class)
 * Due: MM/DD/YYYY
 * Platform/compiler:
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Filipe Faria
*/

public class Procedure {

	private String name;
	private String date;
	private String practitioner;
	private double charges;
	
	public Procedure()
	{
		
	}
	
	public Procedure(String n, String d)
	{
		name = n;
		date = d;
	}
	
	public Procedure(String n, String d, String p, double c)
	{
		name = n;
		date = d;
		practitioner = p;
		charges = c;
	}
	
	public void setName(String n)
	{
		name = n;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setDate(String d)
	{
		date = d;
	}
	
	public String getDate()
	{
		return date;
	}
	
	public void setPractitioner(String p)
	{
		practitioner = p;
	}
	
	public String getPractitioner()
	{
		return practitioner;
	}
	
	public void setCharges(double c)
	{
		charges = c;
	}
	
	public double getCharges()
	{
		return charges;
	}
	
	public String toString()
	{
		return name + " " + date + " " + practitioner + " " + charges;
	}

}
