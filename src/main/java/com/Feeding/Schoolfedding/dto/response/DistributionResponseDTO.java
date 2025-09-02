package com.Feeding.Schoolfedding.dto.response;

import com.Feeding.Schoolfedding.domain.enums.MealType;
import lombok.Data;
import java.util.List;

@Data
public class DistributionResponseDTO {
    private Long id;
    private Long schoolId;
    private List<Item> items;

    @Data
    public static class Item { private Long foodItemId; private Double quantity; private MealType mealType; }
}
