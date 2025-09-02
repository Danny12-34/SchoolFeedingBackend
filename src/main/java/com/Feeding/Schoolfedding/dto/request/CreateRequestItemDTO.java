package com.Feeding.Schoolfedding.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateRequestItemDTO {
    @NotNull private Long foodItemId;
    @NotNull private Double quantity;
}
