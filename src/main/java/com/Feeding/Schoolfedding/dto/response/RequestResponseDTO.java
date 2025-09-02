package com.Feeding.Schoolfedding.dto.response;

import com.Feeding.Schoolfedding.domain.enums.RequestStatus;
import com.Feeding.Schoolfedding.domain.enums.UrgencyLevel;
import lombok.Data;
import java.util.List;

@Data
public class RequestResponseDTO {
    private Long id;
    private Long schoolId;
    private UrgencyLevel urgency;
    private RequestStatus status;
    private List<Item> items;

    @Data
    public static class Item { private Long foodItemId; private Double quantity; }
}
