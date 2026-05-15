package com.example.servicerequestmanagement.service;

import com.example.servicerequestmanagement.dto.request.AssignServiceRequestRequestDto;
import com.example.servicerequestmanagement.dto.request.ServiceRequestCreateRequestDto;
import com.example.servicerequestmanagement.dto.request.ServiceRequestUpdateRequestDto;
import com.example.servicerequestmanagement.dto.request.UpdateRequestPriorityRequestDto;
import com.example.servicerequestmanagement.dto.request.UpdateRequestStatusRequestDto;
import com.example.servicerequestmanagement.dto.response.ServiceRequestResponseDto;
import com.example.servicerequestmanagement.entity.Comment;
import com.example.servicerequestmanagement.entity.RequestPriority;
import com.example.servicerequestmanagement.entity.RequestStatus;
import com.example.servicerequestmanagement.entity.Role;
import com.example.servicerequestmanagement.entity.ServiceRequest;
import com.example.servicerequestmanagement.entity.User;
import com.example.servicerequestmanagement.exception.BadRequestException;
import com.example.servicerequestmanagement.exception.ResourceNotFoundException;
import com.example.servicerequestmanagement.exception.UnauthorizedActionException;
import com.example.servicerequestmanagement.repository.ServiceRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository serviceRequestRepository;
    private final UserService userService;
    private final CommentService commentService;
    private final DtoMapper dtoMapper;

    public ServiceRequestService(ServiceRequestRepository serviceRequestRepository, UserService userService, CommentService commentService, DtoMapper dtoMapper) {
        this.serviceRequestRepository = serviceRequestRepository;
        this.userService = userService;
        this.commentService = commentService;
        this.dtoMapper = dtoMapper;
    }

    public ServiceRequestResponseDto create(ServiceRequestCreateRequestDto dto, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        ServiceRequest request = new ServiceRequest();
        request.setTitle(dto.getTitle());
        request.setDescription(dto.getDescription());
        request.setCustomerName(dto.getCustomerName());
        request.setCustomerEmail(dto.getCustomerEmail());
        request.setPriority(dto.getPriority());
        request.setStatus(RequestStatus.NEW);
        request.setCreatedBy(currentUser);
        ServiceRequest saved = serviceRequestRepository.save(request);
        return dtoMapper.toServiceRequestResponse(saved, List.of());
    }

    public List<ServiceRequestResponseDto> getAll(RequestStatus status, RequestPriority priority, Long assignedEmployeeId, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        List<ServiceRequest> requests;
        if (assignedEmployeeId != null) {
            requests = serviceRequestRepository.findByAssignedEmployeeId(assignedEmployeeId);
        } else if (status != null) {
            requests = serviceRequestRepository.findByStatus(status);
        } else if (priority != null) {
            requests = serviceRequestRepository.findByPriority(priority);
        } else {
            requests = serviceRequestRepository.findAll();
        }
        return requests.stream()
                .filter(request -> canAccessRequest(currentUser, request))
                .map(request -> dtoMapper.toServiceRequestResponse(request, commentService.getCommentEntitiesByRequestId(request.getId())))
                .toList();
    }

    public ServiceRequestResponseDto getById(Long id, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        ServiceRequest request = getEntityById(id);
        validateAccess(currentUser, request);
        List<Comment> comments = commentService.getCommentEntitiesByRequestId(id);
        return dtoMapper.toServiceRequestResponse(request, comments);
    }

    public ServiceRequestResponseDto update(Long id, ServiceRequestUpdateRequestDto dto, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        ServiceRequest request = getEntityById(id);
        validateAccess(currentUser, request);
        request.setTitle(dto.getTitle());
        request.setDescription(dto.getDescription());
        request.setCustomerName(dto.getCustomerName());
        request.setCustomerEmail(dto.getCustomerEmail());
        request.setPriority(dto.getPriority());
        ServiceRequest updated = serviceRequestRepository.save(request);
        return dtoMapper.toServiceRequestResponse(updated, commentService.getCommentEntitiesByRequestId(id));
    }

    public ServiceRequestResponseDto updateStatus(Long id, UpdateRequestStatusRequestDto dto, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        ServiceRequest request = getEntityById(id);
        validateAccess(currentUser, request);
        request.setStatus(dto.getStatus());
        ServiceRequest updated = serviceRequestRepository.save(request);
        return dtoMapper.toServiceRequestResponse(updated, commentService.getCommentEntitiesByRequestId(id));
    }

    public ServiceRequestResponseDto updatePriority(Long id, UpdateRequestPriorityRequestDto dto, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        ServiceRequest request = getEntityById(id);
        validateAccess(currentUser, request);
        request.setPriority(dto.getPriority());
        ServiceRequest updated = serviceRequestRepository.save(request);
        return dtoMapper.toServiceRequestResponse(updated, commentService.getCommentEntitiesByRequestId(id));
    }

    public ServiceRequestResponseDto assign(Long id, AssignServiceRequestRequestDto dto, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        if (currentUser.getRole() != Role.ADMIN) {
            throw new UnauthorizedActionException("Only admins can assign requests");
        }
        ServiceRequest request = getEntityById(id);
        User employee = userService.getUserEntityById(dto.getAssignedEmployeeId());
        if (employee.getRole() != Role.EMPLOYEE) {
            throw new BadRequestException("Assigned user must have EMPLOYEE role");
        }
        request.setAssignedEmployee(employee);
        ServiceRequest updated = serviceRequestRepository.save(request);
        return dtoMapper.toServiceRequestResponse(updated, commentService.getCommentEntitiesByRequestId(id));
    }

    public void delete(Long id, String currentUserEmail) {
        User currentUser = userService.getUserEntityByEmail(currentUserEmail);
        if (currentUser.getRole() != Role.ADMIN) {
            throw new UnauthorizedActionException("Only admins can delete requests");
        }
        ServiceRequest request = getEntityById(id);
        serviceRequestRepository.delete(request);
    }

    public ServiceRequest getEntityById(Long id) {
        return serviceRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service request not found with id: " + id));
    }

    private void validateAccess(User currentUser, ServiceRequest request) {
        if (!canAccessRequest(currentUser, request)) {
            throw new UnauthorizedActionException("You are not allowed to access this request");
        }
    }

    private boolean canAccessRequest(User currentUser, ServiceRequest request) {
        if (currentUser.getRole() == Role.ADMIN) return true;
        if (request.getAssignedEmployee() != null && request.getAssignedEmployee().getId().equals(currentUser.getId())) return true;
        return request.getCreatedBy() != null && request.getCreatedBy().getId().equals(currentUser.getId());
    }
}
