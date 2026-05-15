package com.example.servicerequestmanagement.service;

import com.example.servicerequestmanagement.dto.request.CreateCommentRequestDto;
import com.example.servicerequestmanagement.dto.response.CommentResponseDto;
import com.example.servicerequestmanagement.entity.Comment;
import com.example.servicerequestmanagement.entity.ServiceRequest;
import com.example.servicerequestmanagement.entity.User;
import com.example.servicerequestmanagement.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final DtoMapper dtoMapper;

    public CommentService(CommentRepository commentRepository, DtoMapper dtoMapper) {
        this.commentRepository = commentRepository;
        this.dtoMapper = dtoMapper;
    }

    public CommentResponseDto addComment(ServiceRequest serviceRequest, User author, CreateCommentRequestDto dto) {
        Comment comment = new Comment();
        comment.setContent(dto.getContent());
        comment.setAuthor(author);
        comment.setServiceRequest(serviceRequest);
        Comment saved = commentRepository.save(comment);
        return dtoMapper.toCommentResponse(saved);
    }

    public List<Comment> getCommentEntitiesByRequestId(Long serviceRequestId) {
        return commentRepository.findByServiceRequestIdOrderByCreatedAtAsc(serviceRequestId);
    }

    public List<CommentResponseDto> getCommentsByRequestId(Long serviceRequestId) {
        return commentRepository.findByServiceRequestIdOrderByCreatedAtAsc(serviceRequestId).stream().map(dtoMapper::toCommentResponse).toList();
    }
}
