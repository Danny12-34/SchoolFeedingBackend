package com.Feeding.Schoolfedding.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CreateDeliveryDTO {
    private Long orderId;
    private String status; // "PENDING", "DELIVERED", etc.

    private List<DeliveryItemDTO> items;

    @Data
    public static class DeliveryItemDTO {
        private Long foodItemId;
        private Double quantity;
    }
}
