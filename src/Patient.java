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

public class Patient {

	private String firstName;
	private String middleName;
	private String lastName;
	private String address;
	private String city;
	private String state;
	private String zip;
	private String phoneNumber;
	private String emergencyName;
	private String emergencyContact;
	
	public Patient()
	{
		
	}
	
	public Patient(String fn, String mn, String ln)
	{
		firstName = fn;
		middleName = mn;
		lastName = ln;
	}
	
	public Patient(String fn, String mn, String ln, String a, String c, String s, String z, String pn, String en, String ec)
	{
		firstName = fn;
		middleName = mn;
		lastName = ln;
		address = a;
		city = c;
		state = s;
		zip = z;
		phoneNumber = pn;
		emergencyName = en;
		emergencyContact = ec;
	}
	
	public String buildFullName()
	{
		return firstName + " " + middleName + " " + lastName;
	}
	
	public String buildAddress()
	{
		return address + " " + city + " " + state + " " + zip;
	}
	
	public String buildEmergencyContact()
	{
		return emergencyName + " " + emergencyContact;
	}
	
	public void setFirstName(String fn)
	{
		firstName = fn;
	}
	
	public String getFirstName()
	{
		return firstName;
	}
	
	public void setMiddleName(String mn)
	{
		middleName = mn;
	}
	
	public String getMiddleName()
	{
		return middleName;
	}
	
	public void setLastName(String ln)
	{
		lastName = ln;
	}
	
	public String getLasttName()
	{
		return lastName;
	}
	
	public void setAddress(String ad)
	{
		address = ad;
	}
	
	public String getAddress()
	{
		return address;
	}
	
	public void setCity(String c)
	{
		city = c;
	}
	
	public String getCity()
	{
		return city;
	}
	
	public void setState(String s)
	{
		state = s;
	}
	
	public String getState()
	{
		return state;
	}
	
	public void setZip(String z)
	{
		zip = z;
	}
	
	public String getZip()
	{
		return zip;
	}
	
	public void setPhoneNumber(String pn)
	{
		phoneNumber = pn;
	}
	
	public String getPhoneNumber()
	{
		return phoneNumber;
	}
	
	public void setEmergencyName(String en)
	{
		emergencyName = en;
	}
	
	public String getEmergencyName()
	{
		return emergencyName;
	}
	
	public void setEmergencyContact(String ec)
	{
		emergencyContact = ec;
	}
	
	public String getEmergencyContact()
	{
		return emergencyContact;
	}
	
	public String toString()
	{
		return buildFullName() + " "+ buildAddress() + " "+ buildEmergencyContact();
	}
}
