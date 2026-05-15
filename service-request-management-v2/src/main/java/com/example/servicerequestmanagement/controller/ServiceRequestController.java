package com.example.servicerequestmanagement.controller;

import com.example.servicerequestmanagement.dto.request.AssignServiceRequestRequestDto;
import com.example.servicerequestmanagement.dto.request.ServiceRequestCreateRequestDto;
import com.example.servicerequestmanagement.dto.request.ServiceRequestUpdateRequestDto;
import com.example.servicerequestmanagement.dto.request.UpdateRequestPriorityRequestDto;
import com.example.servicerequestmanagement.dto.request.UpdateRequestStatusRequestDto;
import com.example.servicerequestmanagement.dto.response.ServiceRequestResponseDto;
import com.example.servicerequestmanagement.entity.RequestPriority;
import com.example.servicerequestmanagement.entity.RequestStatus;
import com.example.servicerequestmanagement.service.ServiceRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class ServiceRequestController {

    private final ServiceRequestService serviceRequestService;

    public ServiceRequestController(ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }

    @PostMapping
    public ResponseEntity<ServiceRequestResponseDto> createRequest(@Valid @RequestBody ServiceRequestCreateRequestDto dto, Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceRequestService.create(dto, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<ServiceRequestResponseDto>> getAllRequests(@RequestParam(required = false) RequestStatus status,
                                                                          @RequestParam(required = false) RequestPriority priority,
                                                                          @RequestParam(required = false) Long assignedEmployeeId,
                                                                          Authentication authentication) {
        return ResponseEntity.ok(serviceRequestService.getAll(status, priority, assignedEmployeeId, authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequestResponseDto> getRequestById(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(serviceRequestService.getById(id, authentication.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceRequestResponseDto> updateRequest(@PathVariable Long id,
                                                                   @Valid @RequestBody ServiceRequestUpdateRequestDto dto,
                                                                   Authentication authentication) {
        return ResponseEntity.ok(serviceRequestService.update(id, dto, authentication.getName()));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ServiceRequestResponseDto> updateStatus(@PathVariable Long id,
                                                                  @Valid @RequestBody UpdateRequestStatusRequestDto dto,
                                                                  Authentication authentication) {
        return ResponseEntity.ok(serviceRequestService.updateStatus(id, dto, authentication.getName()));
    }

    @PatchMapping("/{id}/priority")
    public ResponseEntity<ServiceRequestResponseDto> updatePriority(@PathVariable Long id,
                                                                    @Valid @RequestBody UpdateRequestPriorityRequestDto dto,
                                                                    Authentication authentication) {
        return ResponseEntity.ok(serviceRequestService.updatePriority(id, dto, authentication.getName()));
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<ServiceRequestResponseDto> assignRequest(@PathVariable Long id,
                                                                   @Valid @RequestBody AssignServiceRequestRequestDto dto,
                                                                   Authentication authentication) {
        return ResponseEntity.ok(serviceRequestService.assign(id, dto, authentication.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id, Authentication authentication) {
        serviceRequestService.delete(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
