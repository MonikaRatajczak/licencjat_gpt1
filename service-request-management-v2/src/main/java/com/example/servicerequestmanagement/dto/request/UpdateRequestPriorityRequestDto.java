package com.example.servicerequestmanagement.dto.request;

import com.example.servicerequestmanagement.entity.RequestPriority;
import jakarta.validation.constraints.NotNull;

public class UpdateRequestPriorityRequestDto {

    @NotNull(message = "Priority is required")
    private RequestPriority priority;

    public UpdateRequestPriorityRequestDto() {}
    public RequestPriority getPriority() { return priority; }
    public void setPriority(RequestPriority priority) { this.priority = priority; }
}
