package com.Feeding.Schoolfedding.service;

import com.Feeding.Schoolfedding.domain.entity.School;
import com.Feeding.Schoolfedding.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SchoolService {

    private final SchoolRepository schoolRepository;

    @Autowired
    public SchoolService(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    public List<School> findAllSchools() {
        return schoolRepository.findAll();
    }

    public Optional<School> findSchoolById(Long id) {
        return schoolRepository.findById(id);
    }

    public School saveSchool(School school) {
        return schoolRepository.save(school);
    }

    public void deleteSchool(Long id) {
        schoolRepository.deleteById(id);
    }

    public School updateSchool(Long id, School updatedSchool) {
        return schoolRepository.findById(id)
            .map(school -> {
                school.setCode(updatedSchool.getCode());
                school.setSchoolName(updatedSchool.getSchoolName());
                school.setDirectorName(updatedSchool.getDirectorName());
                school.setEmail(updatedSchool.getEmail());
                school.setPhoneNumeber(updatedSchool.getPhoneNumeber());
                school.setSchoolAdress(updatedSchool.getSchoolAdress());
                school.setSchoolstatus(updatedSchool.getSchoolstatus());
                school.setBankaccount(updatedSchool.getBankaccount());
                school.setDistrict(updatedSchool.getDistrict());
                return schoolRepository.save(school);
            })
            .orElseGet(() -> {
                updatedSchool.setId(id);
                return schoolRepository.save(updatedSchool);
            });
    }
}