package com.example.approvalflow.controller;

import com.example.approvalflow.exception.ResourceNotFoundException;
import com.example.approvalflow.model.ApprovalRequest;
import com.example.approvalflow.model.User;
import com.example.approvalflow.enums.RequestStatus;
import java.time.Instant;



public class RequestController {
    User creator = userRepository.findById(dto.createdByUserId())
    .orElseThrow(() -> new ResourceNotFoundException("Creator not found"));
if (!creator.isActive()) throw new BadRequestException("Creator is inactive");

ApprovalRequest request = new ApprovalRequest();
request.setRequestNo(requestNumberService.next()); // unique atomic sequence
request.setTitle(dto.title());
request.setDescription(dto.description());
request.setCategory(dto.category());
request.setPriority(dto.priority());
request.setStatus(RequestStatus.DRAFT);
request.setCreatedBy(new UserSnapshot(creator.getId(), creator.getName()));
request.setCreatedAt(Instant.now());
request.setUpdatedAt(Instant.now());
return requestRepository.save(request);
    
}
