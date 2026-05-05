package com.hrms.controller;
import com.hrms.dto.request.CareersRequestDto;
import com.hrms.dto.response.CareersResponseDto;
import com.hrms.service.CareersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/careers")
public class CareersController {

    @Autowired
    private CareersService careersService;

    @PostMapping("/create-job")
    public ResponseEntity<CareersResponseDto> createJob(@RequestBody CareersRequestDto requestDto) {
        CareersResponseDto response = careersService.createJob(requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/update-job/{id}")
    public ResponseEntity<CareersResponseDto> updateJob(@PathVariable Long id, @RequestBody CareersRequestDto requestDto) {
        CareersResponseDto response = careersService.updateJob(id, requestDto);
        if (response != null) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/patch-job/{id}")
    public ResponseEntity<CareersResponseDto> patchJob(@PathVariable Long id, @RequestBody CareersRequestDto requestDto) {
        CareersResponseDto response = careersService.patchJob(id, requestDto);
        if (response != null) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete-job/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        careersService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get-job-by-id/{id}")
    public ResponseEntity<CareersResponseDto> getJobById(@PathVariable Long id) {
        CareersResponseDto response = careersService.getJobById(id);
        if (response != null) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/get-all-jobs")
    public ResponseEntity<List<CareersResponseDto>> getAllJobs() {
        List<CareersResponseDto> jobs = careersService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/get-jobs-by-dept/department/{dept}")
    public ResponseEntity<List<CareersResponseDto>> getJobsByDept(@PathVariable String dept) {
        List<CareersResponseDto> jobs = careersService.getJobsByDept(dept);
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/get-jobs-by-status/status/{status}")
    public ResponseEntity<List<CareersResponseDto>> getJobsByStatus(@PathVariable String status) {
        List<CareersResponseDto> jobs = careersService.getJobsByStatus(status);
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/get-all-departments/alldepartments")
    public ResponseEntity<List<String>> getAllDepartments() {
        List<String> departments = careersService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }
}
