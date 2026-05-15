package com.example.servicerequestmanagement.repository;

import com.example.servicerequestmanagement.entity.RequestPriority;
import com.example.servicerequestmanagement.entity.RequestStatus;
import com.example.servicerequestmanagement.entity.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
    List<ServiceRequest> findByStatus(RequestStatus status);
    List<ServiceRequest> findByPriority(RequestPriority priority);
    List<ServiceRequest> findByAssignedEmployeeId(Long assignedEmployeeId);
}
