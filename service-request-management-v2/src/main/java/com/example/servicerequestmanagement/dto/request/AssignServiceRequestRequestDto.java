package com.example.servicerequestmanagement.dto.request;

import jakarta.validation.constraints.NotNull;

public class AssignServiceRequestRequestDto {

    @NotNull(message = "Assigned employee id is required")
    private Long assignedEmployeeId;

    public AssignServiceRequestRequestDto() {}
    public Long getAssignedEmployeeId() { return assignedEmployeeId; }
    public void setAssignedEmployeeId(Long assignedEmployeeId) { this.assignedEmployeeId = assignedEmployeeId; }
}
