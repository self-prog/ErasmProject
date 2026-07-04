package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasmProject.dto.AllocationDTO;
import com.erasmProject.service.AllocationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/allocations")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;

    @PostMapping("/add")
    public AllocationDTO addAllocation(@Valid @RequestBody AllocationDTO allocationDTO) {

        return allocationService.saveAllocation(allocationDTO);
    }

    @GetMapping("/details/{id}")
    public AllocationDTO getAllocation(@PathVariable("id") Integer id) {

        return allocationService.getAllocationById(id);
    }

    @GetMapping("/all")
    public List<AllocationDTO> getAllAllocations() {

        return allocationService.getAllAllocations();
    }

    @PutMapping("/update/{id}")
    public AllocationDTO updateAllocation(@Valid @RequestBody AllocationDTO allocationDTO,
            @PathVariable("id") Integer id) {

        return allocationService.updateAllocation(id, allocationDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAllocation(@PathVariable("id") Integer id) {

        allocationService.deleteAllocation(id);
    }

}