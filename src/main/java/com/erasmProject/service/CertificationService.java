package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.CertificationDTO;

public interface CertificationService {

    CertificationDTO saveCertification(CertificationDTO certificationDTO);

    CertificationDTO updateCertification(Integer certificationId, CertificationDTO certificationDTO);

    void deleteCertification(Integer certificationId);

    CertificationDTO getCertificationById(Integer certificationId);

    List<CertificationDTO> getAllCertifications();

}