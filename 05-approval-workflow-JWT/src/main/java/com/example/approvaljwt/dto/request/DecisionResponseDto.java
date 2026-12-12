package com.example.approvaljwt.dto.request;

import java.time.Instant;

import com.example.approvaljwt.model.enums.DecisionOutcome;

public record DecisionResponseDto(
        DecisionOutcome outcome,
        RequestActorDto by,
        String reason,
        Instant at) 
        {
}
