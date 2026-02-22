package com.example.example.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record CustomerRecord(Long id, String firstName, String lastName, String email, List<OrderRecord> orders) {

}
