package com.Feeding.Schoolfedding.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class CreateDistributionDTO {
    @NotNull private Long schoolId;
    @NotNull private List<CreateDistributionItemDTO> items;
}
