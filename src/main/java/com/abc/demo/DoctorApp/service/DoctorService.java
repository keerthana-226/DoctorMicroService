package com.abc.demo.DoctorApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.abc.demo.DoctorApp.HospitalDto.HospitalDto;
import com.abc.demo.DoctorApp.dto.DoctorDto;
import com.abc.demo.DoctorApp.entity.DoctorEntity;
import com.abc.demo.DoctorApp.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    DoctorRepository doctorRepo;

    @Autowired
    RestTemplate template;

    public String createDoctor(DoctorEntity doctorDetails) {
        doctorRepo.save(doctorDetails);
        return "Doctor inserted successfully";
    }

    public List<DoctorEntity> readAllDoctors() {
        return doctorRepo.findAll();
    }

    public ArrayList<Object> readParticularDoctor(int doctorId) {

        DoctorEntity doctorInfo = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor Not Found"));

        DoctorDto dto = new DoctorDto();

        dto.setDoctorId(doctorInfo.getDoctorId());
        dto.setDoctorName(doctorInfo.getDoctorName());
        dto.setDoctorAge(doctorInfo.getDoctorAge());
        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());
        dto.setHospitalId(doctorInfo.getHospitalId());

        int receivedHospitalId = dto.getHospitalId();

        HospitalDto hospitalDetails =
                template.getForObject(
                        "http://HospitalApp/hospital/read/" + receivedHospitalId,
                        HospitalDto.class);

        ArrayList<Object> allDetails = new ArrayList<>();

        allDetails.add(dto);
        allDetails.add(hospitalDetails);

        return allDetails;
    }

  /*  public ArrayList<Object> readParticularDoctor(int doctorId) {

        DoctorEntity doctorInfo = doctorRepo.findById(doctorId).get();

        DoctorDto dto = new DoctorDto();

        dto.setDoctorId(doctorInfo.getDoctorId());
        dto.setDoctorName(doctorInfo.getDoctorName());
        dto.setDoctorAge(doctorInfo.getDoctorAge());
        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());
        dto.setHospitalId(doctorInfo.getHospitalId());

        int receivedHospitalId = dto.getHospitalId();

        

        HospitalDto hospitalDetails =
                WebClient.create().get().uri( "http://HospitalApp/hospital/read/" + receivedHospitalId).retrieve().bodyToMono(HospitalDto.class).block();

        ArrayList<Object> allDetails = new ArrayList<>();

        allDetails.add(dto);
        allDetails.add(hospitalDetails);

        return allDetails;
    }*/
    public String deleteParticularDoctor(int doctorId) {
        doctorRepo.deleteById(doctorId);
        return "Doctor deleted successfully";
    }
}