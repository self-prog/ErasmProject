package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.CertificationDTO;
import com.erasmProject.entity.Certification;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.CertificationMapper;
import com.erasmProject.repository.CertificationRepository;

@ExtendWith(MockitoExtension.class)
public class CertificationServiceImplTest {

    @Mock
    private CertificationRepository certificationRepository;

    @Mock
    private CertificationMapper certificationMapper;

    @InjectMocks
    private CertificationServiceImpl certificationService;

    @Test
    void testSaveCertification() {

        CertificationDTO dto = new CertificationDTO();
        dto.setCertificationId(1);
        dto.setCertificationName("Java");
        dto.setIssuingOrganization("Oracle");
        dto.setIssueDate(LocalDate.now());
        dto.setExpiryDate(LocalDate.now().plusYears(3));

        Certification certification = new Certification();
        certification.setCertificationId(1);

        when(certificationMapper.toEntity(dto)).thenReturn(certification);
        when(certificationRepository.save(certification)).thenReturn(certification);
        when(certificationMapper.toDTO(certification)).thenReturn(dto);

        CertificationDTO result = certificationService.saveCertification(dto);

        assertEquals(1, result.getCertificationId());
        assertEquals("Java", result.getCertificationName());

        verify(certificationRepository).save(certification);
    }

    @Test
    void testGetCertificationById() {

        Certification certification = new Certification();
        certification.setCertificationId(1);

        CertificationDTO dto = new CertificationDTO();
        dto.setCertificationId(1);

        when(certificationRepository.findById(1))
                .thenReturn(Optional.of(certification));

        when(certificationMapper.toDTO(certification))
                .thenReturn(dto);

        CertificationDTO result = certificationService.getCertificationById(1);

        assertEquals(1, result.getCertificationId());
    }

    @Test
    void testGetCertificationById_NotFound() {

        when(certificationRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> certificationService.getCertificationById(1));
    }

    @Test
    void testUpdateCertification() {

        Certification existing = new Certification();
        existing.setCertificationId(1);

        CertificationDTO dto = new CertificationDTO();
        dto.setCertificationName("Spring Boot");
        dto.setIssuingOrganization("VMware");
        dto.setIssueDate(LocalDate.now());
        dto.setExpiryDate(LocalDate.now().plusYears(2));

        Certification updated = new Certification();
        updated.setCertificationId(1);
        updated.setCertificationName("Spring Boot");

        CertificationDTO updatedDTO = new CertificationDTO();
        updatedDTO.setCertificationId(1);
        updatedDTO.setCertificationName("Spring Boot");

        when(certificationRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(certificationRepository.save(existing))
                .thenReturn(updated);

        when(certificationMapper.toDTO(updated))
                .thenReturn(updatedDTO);

        CertificationDTO result =
                certificationService.updateCertification(1, dto);

        assertEquals("Spring Boot", result.getCertificationName());

        verify(certificationRepository).save(existing);
    }

    @Test
    void testUpdateCertification_NotFound() {

        CertificationDTO dto = new CertificationDTO();

        when(certificationRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> certificationService.updateCertification(1, dto));
    }

    @Test
    void testDeleteCertification() {

        certificationService.deleteCertification(1);

        verify(certificationRepository).deleteById(1);
    }

    @Test
    void testGetAllCertifications() {

        Certification c1 = new Certification();
        c1.setCertificationId(1);

        Certification c2 = new Certification();
        c2.setCertificationId(2);

        CertificationDTO d1 = new CertificationDTO();
        d1.setCertificationId(1);

        CertificationDTO d2 = new CertificationDTO();
        d2.setCertificationId(2);

        when(certificationRepository.findAll())
                .thenReturn(Arrays.asList(c1, c2));

        when(certificationMapper.toDTO(c1)).thenReturn(d1);
        when(certificationMapper.toDTO(c2)).thenReturn(d2);

        List<CertificationDTO> result =
                certificationService.getAllCertifications();

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getCertificationId());
        assertEquals(2, result.get(1).getCertificationId());

        verify(certificationRepository).findAll();
    }
}