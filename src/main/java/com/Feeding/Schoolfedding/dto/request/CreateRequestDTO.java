package com.Feeding.Schoolfedding.dto.request;

import com.Feeding.Schoolfedding.domain.enums.UrgencyLevel;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class CreateRequestDTO {
    @NotNull private Long schoolId;
    @NotNull private UrgencyLevel urgency;
    @NotNull private List<CreateRequestItemDTO> items;
}
