package com.tnsif.hw.day5;
public class Teacher extends Person {
	private String id;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getSession() {
		return session;
	}
	public void setSession(String session) {
		this.session = session;
	}
	private String session;
	public Teacher(String name,int age,String city,String id ,String session) {
		super(name,age,city);
		this.id = id;
		this.session = session;
	}
	
	@Override
	public String toString() {
		return "Teacher ["+"name="+getName()+","
				+"age="+getAge()+","
				+"city="+getCity()+","
				+ "id=" + id + ", session=" + session + "]";
	}
	
	}
	
	


