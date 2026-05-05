package com.hrms.service;
import com.hrms.dto.request.CareersRequestDto;
import com.hrms.dto.response.CareersResponseDto;

import java.util.List;

public interface CareersService {
    CareersResponseDto createJob(CareersRequestDto requestDto);
    CareersResponseDto updateJob(Long id, CareersRequestDto requestDto);
    CareersResponseDto patchJob(Long id, CareersRequestDto requestDto);
    void deleteJob(Long id);
    CareersResponseDto getJobById(Long id);
    List<CareersResponseDto> getAllJobs();
    List<CareersResponseDto> getJobsByDept(String dept);
    List<CareersResponseDto> getJobsByStatus(String status);
    List<String> getAllDepartments();
}
