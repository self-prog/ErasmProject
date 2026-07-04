package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.AllocationDTO;

public interface AllocationService {

    AllocationDTO saveAllocation(AllocationDTO allocationDTO);

    AllocationDTO updateAllocation(Integer allocationId, AllocationDTO allocationDTO);

    void deleteAllocation(Integer allocationId);

    AllocationDTO getAllocationById(Integer allocationId);

    List<AllocationDTO> getAllAllocations();

}
