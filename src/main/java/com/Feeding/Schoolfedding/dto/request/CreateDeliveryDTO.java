package com.Feeding.Schoolfedding.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class CreateDeliveryDTO {
    @NotNull private Long orderId;
    @NotNull private List<CreateDeliveryItemDTO> items;
}
