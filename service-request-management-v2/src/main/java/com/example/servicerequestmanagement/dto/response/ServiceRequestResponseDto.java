package com.example.servicerequestmanagement.dto.response;

import com.example.servicerequestmanagement.entity.RequestPriority;
import com.example.servicerequestmanagement.entity.RequestStatus;
import java.time.LocalDateTime;
import java.util.List;

public class ServiceRequestResponseDto {

    private Long id;
    private String title;
    private String description;
    private String customerName;
    private String customerEmail;
    private RequestStatus status;
    private RequestPriority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdByUserId;
    private String createdByUserName;
    private Long assignedEmployeeId;
    private String assignedEmployeeName;
    private List<CommentResponseDto> comments;

    public ServiceRequestResponseDto() {}

    public ServiceRequestResponseDto(Long id, String title, String description, String customerName, String customerEmail,
                                     RequestStatus status, RequestPriority priority, LocalDateTime createdAt,
                                     LocalDateTime updatedAt, Long createdByUserId, String createdByUserName,
                                     Long assignedEmployeeId, String assignedEmployeeName, List<CommentResponseDto> comments) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.status = status;
        this.priority = priority;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdByUserId = createdByUserId;
        this.createdByUserName = createdByUserName;
        this.assignedEmployeeId = assignedEmployeeId;
        this.assignedEmployeeName = assignedEmployeeName;
        this.comments = comments;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    public RequestPriority getPriority() { return priority; }
    public void setPriority(RequestPriority priority) { this.priority = priority; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public Long getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(Long createdByUserId) { this.createdByUserId = createdByUserId; }
    public String getCreatedByUserName() { return createdByUserName; }
    public void setCreatedByUserName(String createdByUserName) { this.createdByUserName = createdByUserName; }
    public Long getAssignedEmployeeId() { return assignedEmployeeId; }
    public void setAssignedEmployeeId(Long assignedEmployeeId) { this.assignedEmployeeId = assignedEmployeeId; }
    public String getAssignedEmployeeName() { return assignedEmployeeName; }
    public void setAssignedEmployeeName(String assignedEmployeeName) { this.assignedEmployeeName = assignedEmployeeName; }
    public List<CommentResponseDto> getComments() { return comments; }
    public void setComments(List<CommentResponseDto> comments) { this.comments = comments; }
}
