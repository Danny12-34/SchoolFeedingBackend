package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Delivery;
import com.Feeding.Schoolfedding.dto.request.CreateDeliveryDTO;
import com.Feeding.Schoolfedding.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    // CREATE
    @PostMapping
    public Delivery createDelivery(@RequestBody CreateDeliveryDTO dto) {
        return deliveryService.createDelivery(dto);
    }

    // RETRIEVE ALL
    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return deliveryService.getAllDeliveries();
    }

    // RETRIEVE ONE BY ID
    @GetMapping("/{id}")
    public Delivery getDelivery(@PathVariable Long id) {
        return deliveryService.getDeliveryById(id);
    }
}
