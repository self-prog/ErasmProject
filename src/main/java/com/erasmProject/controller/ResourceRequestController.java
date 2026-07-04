package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasmProject.dto.ResourceRequestDTO;
import com.erasmProject.service.ResourceRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/resource-requests")
public class ResourceRequestController {

    @Autowired
    private ResourceRequestService resourceRequestService;

    @PostMapping("/add")
    public ResourceRequestDTO addResourceRequest(
            @Valid @RequestBody ResourceRequestDTO resourceRequestDTO) {

        return resourceRequestService.saveResourceRequest(resourceRequestDTO);
    }

    @GetMapping("/details/{id}")
    public ResourceRequestDTO getResourceRequest(@PathVariable("id") Integer id) {

        return resourceRequestService.getResourceRequestById(id);
    }

    @GetMapping("/all")
    public List<ResourceRequestDTO> getAllResourceRequests() {

        return resourceRequestService.getAllResourceRequests();
    }

    @PutMapping("/update/{id}")
    public ResourceRequestDTO updateResourceRequest(
            @Valid @RequestBody ResourceRequestDTO resourceRequestDTO,
            @PathVariable("id") Integer id) {

        return resourceRequestService.updateResourceRequest(id, resourceRequestDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteResourceRequest(@PathVariable("id") Integer id) {

        resourceRequestService.deleteResourceRequest(id);
    }

}