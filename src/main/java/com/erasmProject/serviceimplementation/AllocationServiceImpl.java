package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.AllocationDTO;
import com.erasmProject.entity.Allocation;
import com.erasmProject.entity.Employee;
import com.erasmProject.entity.Project;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.AllocationMapper;
import com.erasmProject.repository.AllocationRepository;
import com.erasmProject.repository.EmployeeRepository;
import com.erasmProject.repository.ProjectRepository;
import com.erasmProject.service.AllocationService;

@Service
public class AllocationServiceImpl implements AllocationService {
	private static final Logger logger =
	        LoggerFactory.getLogger(AllocationServiceImpl.class);

    @Autowired
    private AllocationRepository allocationRepository;

    @Autowired
    private AllocationMapper allocationMapper;
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public AllocationDTO saveAllocation(AllocationDTO allocationDTO) {

        Allocation allocation = new Allocation();

        Employee employee = employeeRepository.findById(
                allocationDTO.getEmployee().getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found"));

        Project project = projectRepository.findById(
                allocationDTO.getProject().getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found"));

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(
                allocationDTO.getAllocationPercentage());
        allocation.setStatus(allocationDTO.getStatus());

        Allocation saved = allocationRepository.save(allocation);

        return allocationMapper.toDTO(saved);
    }

    @Override
    public AllocationDTO updateAllocation(Integer allocationId, AllocationDTO allocationDTO) {
    	logger.info("Updating allocation with ID: {}", allocationId);
        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Allocation not found with id : " + allocationId));

      //  allocation.setEmployee(allocationMapper.toEntity(allocationDTO).getEmployee());
      //  allocation.setProject(allocationMapper.toEntity(allocationDTO).getProject());
        Employee employee = employeeRepository.findById(
                allocationDTO.getEmployee().getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        Project project = projectRepository.findById(
                allocationDTO.getProject().getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(allocationDTO.getAllocationPercentage());
        allocation.setStatus(allocationDTO.getStatus());
        allocation.setAllocationPercentage(allocationDTO.getAllocationPercentage());
        allocation.setStatus(allocationDTO.getStatus());

        Allocation updatedAllocation = allocationRepository.save(allocation);
     	logger.info("Allocation updated successfully.");

        return allocationMapper.toDTO(updatedAllocation);
    }

    @Override
    public void deleteAllocation(Integer allocationId) {
     	logger.info("Deleting allocation with ID: {}", allocationId);

        allocationRepository.deleteById(allocationId);
        logger.info("Allocation deleted successfully.");

    }

    @Override
    public AllocationDTO getAllocationById(Integer allocationId) {
     	logger.info("Fetching allocation with ID: {}", allocationId);
        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Allocation not found with id : " + allocationId));
        return allocationMapper.toDTO(allocation);
    }

    @Override
    public List<AllocationDTO> getAllAllocations() {
     	logger.info("Fetching all allocations.");
        List<Allocation> allocationList = allocationRepository.findAll();

        List<AllocationDTO> allocationDTOList = allocationList.stream()
                .map(allocation -> allocationMapper.toDTO(allocation))
                .collect(Collectors.toList());

        return allocationDTOList;
    }

}