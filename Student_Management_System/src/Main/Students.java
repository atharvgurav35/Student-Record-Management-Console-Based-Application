package Main;

import java.sql.Date;

public class Students {
	private int rno;
	private String name,address,Class1;
	private String DOB;
	String Gender;

	public Students() {
	
	}

	public Students(int rno, String name, String address, String class1, String dOB, String gender) {
		super();
		this.rno = rno;
		this.name = name;
		this.address = address;
		Class1 = class1;
		DOB = dOB;
		Gender = gender;
	}

	public int getRno() {
		return rno;
	}

	public void setRno(int rno) {
		this.rno = rno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getClass1() {
		return Class1;
	}

	public void setClass(String class1) {
		Class1 = class1;
	}

	public String getDOB() {
		return DOB;
	}

	public void setDOB(String dOB) {
		DOB = dOB;
	}

	public String getGender() {
		return Gender;
	}

	public void setGender(String gender) {
		Gender = gender;
	}
	
	

}
