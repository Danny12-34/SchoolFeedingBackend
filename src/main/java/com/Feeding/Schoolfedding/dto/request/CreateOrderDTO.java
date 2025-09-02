package com.Feeding.Schoolfedding.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class CreateOrderDTO {
    @NotNull private Long schoolId;
    @NotNull private Long supplierId;
    private Long sourceRequestId; // optional
    @NotNull private List<CreateOrderItemDTO> items;
}
