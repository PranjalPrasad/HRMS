package com.hrms.service.serviceImpl;
import com.hrms.dto.request.CareersRequestDto;
import com.hrms.dto.response.CareersResponseDto;
import com.hrms.entity.CareersEntity;
import com.hrms.repository.CareersRepository;
import com.hrms.service.CareersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CareersServiceImpl implements CareersService {

    @Autowired
    private CareersRepository careersRepository;

    private CareersResponseDto convertToResponseDto(CareersEntity entity) {
        CareersResponseDto dto = new CareersResponseDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDept(entity.getDept());
        dto.setLocation(entity.getLocation());
        dto.setEmptype(entity.getEmptype());
        dto.setExp(entity.getExp());
        dto.setCount(entity.getCount());
        dto.setSalary(entity.getSalary());
        dto.setDeadline(entity.getDeadline());
        dto.setStatus(entity.getStatus());
        dto.setPriority(entity.getPriority());
        dto.setRoles(entity.getRoles());
        dto.setSkills(entity.getSkills());
        dto.setQual(entity.getQual());
        dto.setPerks(entity.getPerks());
        dto.setAddedOn(entity.getAddedOn());
        return dto;
    }

    private CareersEntity convertToEntity(CareersRequestDto dto) {
        CareersEntity entity = new CareersEntity();
        entity.setTitle(dto.getTitle());
        entity.setDept(dto.getDept());
        entity.setLocation(dto.getLocation());
        entity.setEmptype(dto.getEmptype());
        entity.setExp(dto.getExp());
        entity.setCount(dto.getCount());
        entity.setSalary(dto.getSalary());
        entity.setDeadline(dto.getDeadline());
        entity.setStatus(dto.getStatus());
        entity.setPriority(dto.getPriority());
        entity.setRoles(dto.getRoles());
        entity.setSkills(dto.getSkills());
        entity.setQual(dto.getQual());
        entity.setPerks(dto.getPerks());
        entity.setAddedOn(dto.getAddedOn());
        return entity;
    }

    @Override
    public CareersResponseDto createJob(CareersRequestDto requestDto) {
        CareersEntity entity = convertToEntity(requestDto);
        CareersEntity savedEntity = careersRepository.save(entity);
        return convertToResponseDto(savedEntity);
    }

    @Override
    public CareersResponseDto updateJob(Long id, CareersRequestDto requestDto) {
        CareersEntity existingEntity = careersRepository.findById(id).orElse(null);
        if (existingEntity != null) {
            existingEntity.setTitle(requestDto.getTitle());
            existingEntity.setDept(requestDto.getDept());
            existingEntity.setLocation(requestDto.getLocation());
            existingEntity.setEmptype(requestDto.getEmptype());
            existingEntity.setExp(requestDto.getExp());
            existingEntity.setCount(requestDto.getCount());
            existingEntity.setSalary(requestDto.getSalary());
            existingEntity.setDeadline(requestDto.getDeadline());
            existingEntity.setStatus(requestDto.getStatus());
            existingEntity.setPriority(requestDto.getPriority());
            existingEntity.setRoles(requestDto.getRoles());
            existingEntity.setSkills(requestDto.getSkills());
            existingEntity.setQual(requestDto.getQual());
            existingEntity.setPerks(requestDto.getPerks());
            existingEntity.setAddedOn(requestDto.getAddedOn());
            CareersEntity updatedEntity = careersRepository.save(existingEntity);
            return convertToResponseDto(updatedEntity);
        }
        return null;
    }

    @Override
    public CareersResponseDto patchJob(Long id, CareersRequestDto requestDto) {
        CareersEntity existingEntity = careersRepository.findById(id).orElse(null);
        if (existingEntity != null) {
            if (requestDto.getTitle() != null) existingEntity.setTitle(requestDto.getTitle());
            if (requestDto.getDept() != null) existingEntity.setDept(requestDto.getDept());
            if (requestDto.getLocation() != null) existingEntity.setLocation(requestDto.getLocation());
            if (requestDto.getEmptype() != null) existingEntity.setEmptype(requestDto.getEmptype());
            if (requestDto.getExp() != null) existingEntity.setExp(requestDto.getExp());
            if (requestDto.getCount() != null) existingEntity.setCount(requestDto.getCount());
            if (requestDto.getSalary() != null) existingEntity.setSalary(requestDto.getSalary());
            if (requestDto.getDeadline() != null) existingEntity.setDeadline(requestDto.getDeadline());
            if (requestDto.getStatus() != null) existingEntity.setStatus(requestDto.getStatus());
            if (requestDto.getPriority() != null) existingEntity.setPriority(requestDto.getPriority());
            if (requestDto.getRoles() != null) existingEntity.setRoles(requestDto.getRoles());
            if (requestDto.getSkills() != null) existingEntity.setSkills(requestDto.getSkills());
            if (requestDto.getQual() != null) existingEntity.setQual(requestDto.getQual());
            if (requestDto.getPerks() != null) existingEntity.setPerks(requestDto.getPerks());
            if (requestDto.getAddedOn() != null) existingEntity.setAddedOn(requestDto.getAddedOn());

            CareersEntity patchedEntity = careersRepository.save(existingEntity);
            return convertToResponseDto(patchedEntity);
        }
        return null;
    }

    @Override
    public void deleteJob(Long id) {
        careersRepository.deleteById(id);
    }

    @Override
    public CareersResponseDto getJobById(Long id) {
        CareersEntity entity = careersRepository.findById(id).orElse(null);
        if (entity != null) {
            return convertToResponseDto(entity);
        }
        return null;
    }

    @Override
    public List<CareersResponseDto> getAllJobs() {
        return careersRepository.findAll().stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CareersResponseDto> getJobsByDept(String dept) {
        return careersRepository.findByDept(dept).stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CareersResponseDto> getJobsByStatus(String status) {
        return careersRepository.findByStatus(status).stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getAllDepartments() {
        return careersRepository.findAllDepartments();
    }
}
