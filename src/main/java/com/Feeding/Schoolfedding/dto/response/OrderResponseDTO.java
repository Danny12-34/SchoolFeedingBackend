package com.Feeding.Schoolfedding.dto.response;

import com.Feeding.Schoolfedding.domain.enums.OrderStatus;
import lombok.Data;
import java.util.List;

@Data
public class OrderResponseDTO {
    private Long id;
    private Long schoolId;
    private Long supplierId;
    private Long sourceRequestId;
    private OrderStatus status;
    private List<Item> items;

    @Data
    public static class Item { private Long foodItemId; private Double quantity; }
}
