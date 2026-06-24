package com.abc.demo.springbootdoctor.DTO;

public class HospitalDto {
	private String hospitalName;
	private String hospitalLocation;
	
	
	
	public HospitalDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HospitalDto(String hospitalName, String hospitalLocation) {
		super();
		this.hospitalName = hospitalName;
		this.hospitalLocation = hospitalLocation;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getHospitalLocation() {
		return hospitalLocation;
	}
	public void setHospitalLocation(String hospitalLocation) {
		this.hospitalLocation = hospitalLocation;
	}
	

}