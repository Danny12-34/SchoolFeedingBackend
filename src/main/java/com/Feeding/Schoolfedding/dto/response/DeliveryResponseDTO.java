package com.Feeding.Schoolfedding.dto.response;

import com.Feeding.Schoolfedding.domain.enums.DeliveryStatus;
import lombok.Data;
import java.util.List;

@Data
public class DeliveryResponseDTO {
    private Long id;
    private Long orderId;
    private DeliveryStatus status;
    private List<Item> items;

    @Data
    public static class Item { private Long foodItemId; private Double quantity; }
}
