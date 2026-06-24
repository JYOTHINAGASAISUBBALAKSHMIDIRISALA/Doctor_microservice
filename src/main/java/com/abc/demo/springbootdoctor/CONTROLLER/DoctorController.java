package com.abc.demo.springbootdoctor.CONTROLLER;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.springbootdoctor.ENTITY.DoctorEntity;
import com.abc.demo.springbootdoctor.SERVICE.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

//	collect the data from postman ==> create a method
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping("/create")
	public DoctorEntity recieveData(@RequestBody DoctorEntity doctorDetails)
	{
//		give these details to service layer
		
		System.out.println(doctorDetails.getDoctorId());
		System.out.println(doctorDetails.getDoctorName());
		System.out.println(doctorDetails.getDoctorAge());
		System.out.println(doctorDetails.getDoctorSpeciality());
		System.out.println(doctorDetails.getDoctorSalary());
		
		System.out.println("Received Successfully");
	
	    return doctorService.CreateDoctor(doctorDetails);
		
	}
	@GetMapping("/readall")
	public List<DoctorEntity>getAlldoctors(){
		return doctorService.readAllDoctors();
		
	}
//	@GetMapping("/{id}")
//	public DoctorDto getdoctorid(@PathVariable int id) {
//		return doctorService.readParticularDoctor(id);
//	}
	//for resttemplate
	@GetMapping("/{id}")
	public ArrayList<Object> getdoctorid(@PathVariable int id) {
	    return doctorService.readParticularDoctor(id);
	}

}