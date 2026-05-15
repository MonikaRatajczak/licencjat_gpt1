package com.example.servicerequestmanagement.controller;

import com.example.servicerequestmanagement.dto.request.CreateCommentRequestDto;
import com.example.servicerequestmanagement.dto.response.CommentResponseDto;
import com.example.servicerequestmanagement.entity.ServiceRequest;
import com.example.servicerequestmanagement.entity.User;
import com.example.servicerequestmanagement.service.CommentService;
import com.example.servicerequestmanagement.service.ServiceRequestService;
import com.example.servicerequestmanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests/{requestId}/comments")
public class CommentController {

    private final CommentService commentService;
    private final ServiceRequestService serviceRequestService;
    private final UserService userService;

    public CommentController(CommentService commentService, ServiceRequestService serviceRequestService, UserService userService) {
        this.commentService = commentService;
        this.serviceRequestService = serviceRequestService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<CommentResponseDto> addComment(@PathVariable Long requestId,
                                                         @Valid @RequestBody CreateCommentRequestDto dto,
                                                         Authentication authentication) {
        ServiceRequest request = serviceRequestService.getEntityById(requestId);
        serviceRequestService.getById(requestId, authentication.getName());
        User author = userService.getUserEntityByEmail(authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.addComment(request, author, dto));
    }

    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> getComments(@PathVariable Long requestId, Authentication authentication) {
        serviceRequestService.getById(requestId, authentication.getName());
        return ResponseEntity.ok(commentService.getCommentsByRequestId(requestId));
    }
}
