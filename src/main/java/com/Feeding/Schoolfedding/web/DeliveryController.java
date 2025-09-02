package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Delivery;
import com.Feeding.Schoolfedding.dto.request.CreateDeliveryDTO;
import com.Feeding.Schoolfedding.dto.response.DeliveryResponseDTO;
import com.Feeding.Schoolfedding.repository.DeliveryRepository;
import com.Feeding.Schoolfedding.service.DeliveryWorkflowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController extends BasicCrudController<Delivery> {
    private final DeliveryWorkflowService service;
    public DeliveryController(DeliveryRepository repo, DeliveryWorkflowService service) {
        super(repo); this.service = service;
    }

    @PostMapping("/record")
    public DeliveryResponseDTO record(@Valid @RequestBody CreateDeliveryDTO dto) {
        return service.recordDelivery(dto);
    }
}
