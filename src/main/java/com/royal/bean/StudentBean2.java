package com.royal.bean;

public class StudentBean2 {

	private int id;
	private String fullname;
	private String email;
	private int age;    	
	private String dob;
	private String gender;
	private String hobbies[] ;
	private String course;
	private String address;
	
	public StudentBean2()
	{
		
	}

	public StudentBean2(int id, String fullname, String email, int age, String dob, String gender, String[] hobbies,
			String course, String address) {
		this.id = id;
		this.fullname = fullname;
		this.email = email;
		this.age = age;
		this.dob = dob;
		this.gender = gender;
		this.hobbies = hobbies;
		this.course = course;
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String[] getHobbies() {
		return hobbies;
	}

	public void setHobbies(String[] hobbies) {
		this.hobbies = hobbies;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	public boolean isAvailableHobbies(String hobby)
	{
		if(hobbies == null)
		{
			return false;
		}
		
		for(int i = 0 ; i < hobbies.length ; i++)
		{
			if(hobbies[i].equals(hobby))
				return true;
		}
		return false;
	}
	public String getHobbiesStr()
	{
		String hobbiesStr = "";
		for(int i = 0 ; i < hobbies.length ; i++)
		{
			if(i < hobbies.length - 1)
				hobbiesStr = hobbiesStr + hobbies[i] + ",";
			else
				hobbiesStr = hobbiesStr + hobbies[i];
		}
		return hobbiesStr;
	}
}
