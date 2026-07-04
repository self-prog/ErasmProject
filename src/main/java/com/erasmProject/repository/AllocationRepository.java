package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erasmProject.entity.Allocation;

public interface AllocationRepository extends JpaRepository<Allocation, Integer> {

}