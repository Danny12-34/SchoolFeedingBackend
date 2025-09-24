package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.School;
import com.Feeding.Schoolfedding.service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/schools")
@CrossOrigin(origins = "http://localhost:3001") // Configure CORS for your frontend



public class SchoolController {

    private final SchoolService schoolService;

    @Autowired
    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    // Get all schools
    @GetMapping
    public ResponseEntity<List<School>> getAllSchools() {
        List<School> schools = schoolService.findAllSchools();
        return new ResponseEntity<>(schools, HttpStatus.OK);
    }

    // Get a single school by ID
    @GetMapping("/{id}")
    public ResponseEntity<School> getSchoolById(@PathVariable Long id) {
        return schoolService.findSchoolById(id)
            .map(school -> new ResponseEntity<>(school, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Create a new school
    @PostMapping
    public ResponseEntity<School> createSchool(@RequestBody School school) {
        School newSchool = schoolService.saveSchool(school);
        return new ResponseEntity<>(newSchool, HttpStatus.CREATED);
    }

    // Update an existing school
    @PutMapping("/{id}")
    public ResponseEntity<School> updateSchool(@PathVariable Long id, @RequestBody School updatedSchool) {
        School school = schoolService.updateSchool(id, updatedSchool);
        return new ResponseEntity<>(school, HttpStatus.OK);
    }

    // Delete a school
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchool(@PathVariable Long id) {
        schoolService.deleteSchool(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}