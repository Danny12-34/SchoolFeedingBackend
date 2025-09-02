package com.Feeding.Schoolfedding.dto.request;

import com.Feeding.Schoolfedding.domain.enums.MealType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateDistributionItemDTO {
    @NotNull private Long foodItemId;
    @NotNull private Double quantity;
    @NotNull private MealType mealType;
}
