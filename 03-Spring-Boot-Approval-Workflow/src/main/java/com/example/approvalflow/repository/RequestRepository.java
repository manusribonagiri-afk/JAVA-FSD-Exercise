package com.example.approvalflow.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.approvalflow.enums.RequestStatus;
import com.example.approvalflow.model.ApprovalRequest;

public interface RequestRepository extends MongoRepository<ApprovalRequest, String> {
    Optional<ApprovalRequest> findByRequestNo(String requestNo);
    List<ApprovalRequest> findByCreatedByUserIdAndDeletedFalse(String userId);
    List<ApprovalRequest> findByAssignedReviewerUserIdAndStatusAndDeletedFalse(
        String reviewerId, RequestStatus status);
        boolean existsByRequestNo(String requestNo);
}