package com.example.approvaljwt.dto.request;


import java.time.Instant;

import com.example.approvaljwt.model.enums.HistoryAction;
import com.example.approvaljwt.model.enums.RequestStatus;


public record HistoryEntryResponseDto(
        HistoryAction action,
        RequestStatus fromStatus,
        RequestStatus toStatus,
        RequestActorDto performedBy,
        String remarks,
        Instant at) {
}