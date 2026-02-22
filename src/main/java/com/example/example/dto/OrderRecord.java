package com.example.example.dto;

import lombok.Builder;

@Builder
public record OrderRecord(Long id, Long customerId, String orderNumber, String status, String descriptionProduct) {
}
