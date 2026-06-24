package com.abc.demo.springbootdoctor.SERVICE;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.abc.demo.springbootdoctor.DTO.DoctorDto;
import com.abc.demo.springbootdoctor.DTO.HospitalDto;
import com.abc.demo.springbootdoctor.ENTITY.DoctorEntity;
import com.abc.demo.springbootdoctor.REPOSITORY.DoctorRepository;


@Service
public class DoctorService {
	@Autowired 
	DoctorRepository repo;
	@Autowired
	RestTemplate template;
//	@Autowired
//	WebClient webclient;
	
	public DoctorEntity CreateDoctor(DoctorEntity doctor) {
	    return repo.save(doctor);
	}
	public List <DoctorEntity> readAllDoctors()
	{
	
		
		return repo.findAll() ;
		 
	}

	public ArrayList readParticularDoctor(int id)
	{
//		DoctorEntity doctorinfo=repo.findById(id).get();
//		DoctorDto dto=new DoctorDto();
//		dto.setDoctorId(doctorinfo.getDoctorId());
//		dto.setDoctorName(doctorinfo.getDoctorName());
//		dto.setDoctorAge(doctorinfo.getDoctorAge());
//		dto.setDoctorSpeciality(doctorinfo.getDoctorSpeciality());
//	    return dto;
		
		//using rest template 
		DoctorEntity doctorinfo = repo.findById(id).get();
		 DoctorDto doctorDto = new DoctorDto();

	    doctorDto.setDoctorId(doctorinfo.getDoctorId());
		doctorDto.setDoctorName(doctorinfo.getDoctorName());
		doctorDto.setDoctorAge(doctorinfo.getDoctorAge());
		doctorDto.setDoctorSpeciality(doctorinfo.getDoctorSpeciality());
		doctorDto.setHospitalId(doctorinfo.getHospitalId());

		int receivehospitalid = doctorinfo.getHospitalId();

//		RestTemplate template = new RestTemplate();
//		HospitalDto hospitalDetails =
//			    template.getForObject(
//			        "http://localhost:8082/hospital/" + receivehospitalid,
//			        HospitalDto.class
//			    );

		HospitalDto hospitalDetails =
		    template.getForEntity(
		        "http://springboothospital:8082/hospital/" + receivehospitalid,
		        HospitalDto.class
		    ).getBody();

		ArrayList<Object> allDetails = new ArrayList<>();

		allDetails.add(doctorDto);
		allDetails.add(hospitalDetails);

		return allDetails;	
	}
	
	public void deleteParticularDoctor()
	{
		
	}

}