package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.CertificationDTO;
import com.erasmProject.entity.Certification;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.CertificationMapper;
import com.erasmProject.repository.CertificationRepository;
import com.erasmProject.service.CertificationService;

@Service
public class CertificationServiceImpl implements CertificationService {
	private static final Logger logger =
	        LoggerFactory.getLogger(CertificationServiceImpl.class);

    @Autowired
    private CertificationRepository certificationRepository;

    @Autowired
    private CertificationMapper certificationMapper;

    @Override
    public CertificationDTO saveCertification(CertificationDTO certificationDTO) {
    	    logger.info("Creating certification: {}", certificationDTO.getCertificationName());

        Certification certification = certificationMapper.toEntity(certificationDTO);
        Certification savedCertification = certificationRepository.save(certification);
        logger.info("Certification created successfully.");

        return certificationMapper.toDTO(savedCertification);
    }

    @Override
    public CertificationDTO updateCertification(Integer certificationId,
            CertificationDTO certificationDTO) {
    	logger.info("Updating certification with ID: {}", certificationId);

        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Certification not found with id : " + certificationId));

        certification.setCertificationName(certificationDTO.getCertificationName());
        certification.setIssuingOrganization(certificationDTO.getIssuingOrganization());
        certification.setIssueDate(certificationDTO.getIssueDate());
        certification.setExpiryDate(certificationDTO.getExpiryDate());

        Certification updatedCertification = certificationRepository.save(certification);
        logger.info("Certification updated successfully.");

        return certificationMapper.toDTO(updatedCertification);
    }

    @Override
    public void deleteCertification(Integer certificationId) {
    	logger.info("Deleting certification with ID: {}", certificationId);

        certificationRepository.deleteById(certificationId);
        logger.info("Certification deleted successfully.");


    }

    @Override
    public CertificationDTO getCertificationById(Integer certificationId) {
    	logger.info("Fetching certification with ID: {}", certificationId);

        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Certification not found with id : " + certificationId));

        return certificationMapper.toDTO(certification);
    }

    @Override
    public List<CertificationDTO> getAllCertifications() {
    	logger.info("Fetching all certifications.");

        List<Certification> certificationList = certificationRepository.findAll();

        List<CertificationDTO> certificationDTOList = certificationList.stream()
                .map(certification -> certificationMapper.toDTO(certification))
                .collect(Collectors.toList());

        return certificationDTOList;
    }

}