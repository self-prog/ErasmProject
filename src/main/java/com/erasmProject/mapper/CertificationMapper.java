package com.erasmProject.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.CertificationDTO;
import com.erasmProject.entity.Certification;

@Component
public class CertificationMapper {

    public CertificationDTO toDTO(Certification certification) {

        if (certification == null)
            return null;

        CertificationDTO dto = new CertificationDTO();

        dto.setCertificationId(certification.getCertificationId());
        dto.setCertificationName(certification.getCertificationName());
        dto.setIssuingOrganization(certification.getIssuingOrganization());
        dto.setIssueDate(certification.getIssueDate());
        dto.setExpiryDate(certification.getExpiryDate());

        return dto;
    }

    public Certification toEntity(CertificationDTO dto) {

        if (dto == null)
            return null;

        Certification certification = new Certification();

        certification.setCertificationId(dto.getCertificationId());
        certification.setCertificationName(dto.getCertificationName());
        certification.setIssuingOrganization(dto.getIssuingOrganization());
        certification.setIssueDate(dto.getIssueDate());
        certification.setExpiryDate(dto.getExpiryDate());

        return certification;
    }

}