
import java.time.LocalDate;
import java.time.LocalTime;

public class Patient implements Comparable {

	private String fullName;
	private LocalDate birthday;
	private String phoneNum;
	private String address;
	private String motivoVisista;
	private String iD;
	private LocalDate arrivalDate;
	private LocalTime arrivalTime;
	private LocalTime leaveTime;
	
	public Patient()
	{
		this.fullName = null;
		this.birthday = null;
		this.phoneNum = null;
		this.address = null;
		this.motivoVisista = null;
		this.iD = null;
		this.arrivalDate = null;
		this.arrivalTime = null;
		this.leaveTime = null;
	}
	
	/**
	 * @param fullName
	 * @param birthday
	 * @param phoneNum
	 * @param address
	 * @param motivoVisista
	 * @param iD
	 * @param arrivalDate
	 * @param arrivalTime
	 * @param leaveTime
	 */
	public Patient(String fullName, LocalDate birthday, String phoneNum, String address, String motivoVisista,
			String iD, LocalDate arrivalDate, LocalTime arrivalTime, LocalTime leaveTime) {
		super();
		this.fullName = fullName;
		this.birthday = birthday;
		this.phoneNum = phoneNum;
		this.address = address;
		this.motivoVisista = motivoVisista;
		this.iD = iD;
		this.arrivalDate = arrivalDate;
		this.arrivalTime = arrivalTime;
		this.leaveTime = leaveTime;
	}
	
	public Patient(Patient obj) {
		// TODO Auto-generated constructor stub
		this.fullName = obj.getFullName();
		this.birthday = obj.getBirthday();
		this.phoneNum = obj.getPhoneNum();
		this.address = obj.getAddress();
		this.motivoVisista = obj.getMotivoVisista();
		this.iD = obj.getID();
		this.arrivalDate = obj.getArrivalDate();
		this.arrivalTime = obj.getArrivalTime();
		this.leaveTime = obj.getLeaveTime();
	}

	/**
	 * @return the fullName
	 */
	public String getFullName() {
		return fullName;
	}

	/**
	 * @param fullName the fullName to set
	 */
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	/**
	 * @return the birthday
	 */
	public LocalDate getBirthday() {
		return birthday;
	}

	/**
	 * @param birthday the birthday to set
	 */
	public void setBirthday(LocalDate birthday) {
		this.birthday = birthday;
	}

	/**
	 * @return the phoneNum
	 */
	public String getPhoneNum() {
		return phoneNum;
	}

	/**
	 * @param phoneNum the phoneNum to set
	 */
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address the address to set
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the motivoVisista
	 */
	public String getMotivoVisista() {
		return motivoVisista;
	}

	/**
	 * @param motivoVisista the motivoVisista to set
	 */
	public void setMotivoVisista(String motivoVisista) {
		this.motivoVisista = motivoVisista;
	}

	/**
	 * @return the iD
	 */
	public String getID() {
		return iD;
	}

	/**
	 * @param iD the iD to set
	 */
	public void setID(String iD) {
		this.iD = iD;
	}		
	
	/**
	 * @return the arrivalDate
	 */
	public LocalDate getArrivalDate() {
		return arrivalDate;
	}

	/**
	 * @param arrivalDate the arrivalDate to set
	 */
	public void setArrivalDate(LocalDate arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	/**
	 * @return the arrivalTime
	 */
	public LocalTime getArrivalTime() {
		return arrivalTime;
	}

	/**
	 * @param arrivalTime the arrivalTime to set
	 */
	public void setArrivalTime(LocalTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	/**
	 * @return the leaveTime
	 */
	public LocalTime getLeaveTime() {
		return leaveTime;
	}

	/**
	 * @param leaveTime the leaveTime to set
	 */
	public void setLeaveTime(LocalTime leaveTime) {
		this.leaveTime = leaveTime;
	}

	public int getAge()
	{
		int year;
		int yearNow;
		int edad;
		LocalDate dateNow = LocalDate.now();
		year = this.birthday.getYear();
		yearNow = dateNow.getYear();
		edad = yearNow - year;
		LocalDate birthdayday = LocalDate.of(yearNow, this.birthday.getMonthValue(), this.birthday.getDayOfMonth());
		
		if (birthdayday.isBefore(dateNow))
		{
			return edad;
		}
		else
		{
			return edad - 1;
		}
		
	}

	public int compare(Patient p1, Patient p2) 
	{
		if(p1.equals(p2))
		{		
			 if (p1.getAge() >= 60 && p2.getAge() < 60) 
			 {
				 return 1;
		     }
		     if (p2.getAge() >= 60 && p1.getAge() < 60) 
		     {
		    	 return -1;
		     }
		     else 
		     {
		    	 return 0; 
		     }
		}
		else
		{
			return 0;
		}
		
	}

	@Override
	public String toString() {
		return "Patient [fullName=" + fullName + ", birthday=" + birthday + ", phoneNum=" + phoneNum + ", address="
				+ address + ", motivoVisista=" + motivoVisista + ", iD=" + iD + ", arrivalDate=" + arrivalDate
				+ ", arrivalTime=" + arrivalTime + ", leaveTime=" + leaveTime + "]";
	}

	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		return 0;
	}

}
