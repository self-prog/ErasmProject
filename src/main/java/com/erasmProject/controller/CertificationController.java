package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasmProject.dto.CertificationDTO;
import com.erasmProject.service.CertificationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/certifications")
public class CertificationController {

    @Autowired
    private CertificationService certificationService;

    @PostMapping("/add")
    public CertificationDTO addCertification(
            @Valid @RequestBody CertificationDTO certificationDTO) {

        return certificationService.saveCertification(certificationDTO);
    }

    @GetMapping("/details/{id}")
    public CertificationDTO getCertification(@PathVariable("id") Integer id) {

        return certificationService.getCertificationById(id);
    }

    @GetMapping("/all")
    public List<CertificationDTO> getAllCertifications() {

        return certificationService.getAllCertifications();
    }

    @PutMapping("/update/{id}")
    public CertificationDTO updateCertification(
            @Valid @RequestBody CertificationDTO certificationDTO,
            @PathVariable("id") Integer id) {

        return certificationService.updateCertification(id, certificationDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCertification(@PathVariable("id") Integer id) {

        certificationService.deleteCertification(id);
    }

}