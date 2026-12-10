package com.example.approvalflow.model;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.approvalflow.enums.RequestCategory;
import com.example.approvalflow.enums.RequestPriority;
import com.example.approvalflow.enums.RequestStatus;

@Document(collection = "requests")
public class ApprovalRequest {
    @Id private String id;
    private String requestNo;
    private String title;
    private String description;
    private RequestCategory category;
    private RequestPriority priority;
    private RequestStatus status;
    private UserSnapshot createdBy;
    private UserSnapshot assignedReviewer;
    private Instant submittedAt;
    private SlaInfo sla;
    private Instant escalatedAt;
    private Decision decision;
    private Instant closedAt;
    private boolean archived;
    private Instant archivedAt;
    private boolean deleted;
    private Instant deletedAt;
    private List<HistoryEntry> history = new ArrayList<>();
    private Instant createdAt, updatedAt;
    private int version;
    static class UserSnapshot { String userId; String name; }
    static class SlaInfo { Instant dueAt; boolean breached; Instant breachedAt; }
    static class Decision { String outcome; DecisionActor by; String reason; Instant at; }
    static class DecisionActor { String userId; String name; String role; }
    static class HistoryEntry { String action; RequestStatus fromStatus; RequestStatus toStatus; DecisionActor performedBy; String remarks; Instant at; }
  // getters, setters, constructors
}
