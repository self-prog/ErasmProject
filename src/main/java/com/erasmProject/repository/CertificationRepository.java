package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erasmProject.entity.Certification;

public interface CertificationRepository extends JpaRepository<Certification, Integer> {

}