package com.example.servicerequestmanagement.service;

import com.example.servicerequestmanagement.dto.response.CommentResponseDto;
import com.example.servicerequestmanagement.dto.response.ServiceRequestResponseDto;
import com.example.servicerequestmanagement.dto.response.UserResponseDto;
import com.example.servicerequestmanagement.entity.Comment;
import com.example.servicerequestmanagement.entity.ServiceRequest;
import com.example.servicerequestmanagement.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DtoMapper {

    public UserResponseDto toUserResponse(User user) {
        return new UserResponseDto(user.getId(), user.getFullName(), user.getEmail(), user.getRole(), user.getActive(), user.getCreatedAt());
    }

    public CommentResponseDto toCommentResponse(Comment comment) {
        return new CommentResponseDto(comment.getId(), comment.getContent(), comment.getCreatedAt(), comment.getAuthor().getId(), comment.getAuthor().getFullName());
    }

    public ServiceRequestResponseDto toServiceRequestResponse(ServiceRequest request, List<Comment> comments) {
        return new ServiceRequestResponseDto(
                request.getId(),
                request.getTitle(),
                request.getDescription(),
                request.getCustomerName(),
                request.getCustomerEmail(),
                request.getStatus(),
                request.getPriority(),
                request.getCreatedAt(),
                request.getUpdatedAt(),
                request.getCreatedBy().getId(),
                request.getCreatedBy().getFullName(),
                request.getAssignedEmployee() != null ? request.getAssignedEmployee().getId() : null,
                request.getAssignedEmployee() != null ? request.getAssignedEmployee().getFullName() : null,
                comments.stream().map(this::toCommentResponse).toList()
        );
    }
}
