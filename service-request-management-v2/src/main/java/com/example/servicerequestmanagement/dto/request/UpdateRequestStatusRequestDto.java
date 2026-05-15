package com.example.servicerequestmanagement.dto.request;

import com.example.servicerequestmanagement.entity.RequestStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateRequestStatusRequestDto {

    @NotNull(message = "Status is required")
    private RequestStatus status;

    public UpdateRequestStatusRequestDto() {}
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
}
