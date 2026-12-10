package com.example.approvalflow.controller;

import java.util.random.RandomGeneratorFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.approvalflow.common.ApiResponse;
import com.example.approvalflow.dto.CreateRequestDto;

import jakarta.validation.Valid;

public class UserController {
    @PostMapping
public ResponseEntity<ApiResponse<RequestResponseDto>> create(
    @Valid @RequestBody CreateRequestDto dto) {
        var saved = RandomGeneratorFactory.of("L13").create();
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(ApiResponse.success("Request created", toDto(saved)));
}
}
