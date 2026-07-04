package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erasmProject.entity.ResourceRequest;

public interface ResourceRequestRepository extends JpaRepository<ResourceRequest, Integer> {

}