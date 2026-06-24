package com.abc.demo.springbootdoctor.DTO;

public class DoctorDto {
  private int DoctorId;
  private String DoctorName;
  private int DoctorAge;
  private String DoctorSpeciality;
  private int hospitalId;
  
  
  
  public DoctorDto() {
	super();
	// TODO Auto-generated constructor stub
}
  public DoctorDto(int doctorId, String doctorName, int doctorAge, String doctorSpeciality, int hospitalId) {
	super();
	DoctorId = doctorId;
	DoctorName = doctorName;
	DoctorAge = doctorAge;
	DoctorSpeciality = doctorSpeciality;
	this.hospitalId = hospitalId;
}
  public int getDoctorId() {
	return DoctorId;
  }
  public void setDoctorId(int doctorId) {
	DoctorId = doctorId;
  }
  public String getDoctorName() {
	return DoctorName;
  }
  public void setDoctorName(String doctorName) {
	DoctorName = doctorName;
  }
  public int getDoctorAge() {
	return DoctorAge;
  }
  public void setDoctorAge(int doctorAge) {
	DoctorAge = doctorAge;
  }
  public String getDoctorSpeciality() {
	return DoctorSpeciality;
  }
  public void setDoctorSpeciality(String doctorSpeciality) {
	DoctorSpeciality = doctorSpeciality;
  }
  public int getHospitalId() {
	return hospitalId;
  }
  public void setHospitalId(int hospitalId) {
	this.hospitalId = hospitalId;
  }
  
 

}