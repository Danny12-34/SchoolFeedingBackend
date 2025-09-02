package com.Feeding.Schoolfedding.service;

import com.Feeding.Schoolfedding.domain.entity.*;
import com.Feeding.Schoolfedding.domain.enums.DeliveryStatus;
import com.Feeding.Schoolfedding.domain.enums.InventoryStatus;
import com.Feeding.Schoolfedding.dto.request.CreateDeliveryDTO;
import com.Feeding.Schoolfedding.dto.response.DeliveryResponseDTO;
import com.Feeding.Schoolfedding.repository.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeliveryWorkflowService {
    private final OrderRepository orderRepo;
    private final FoodItemRepository foodRepo;
    private final DeliveryRepository deliveryRepo;
    private final DeliveryItemRepository deliveryItemRepo;
    private final InventoryRepository inventoryRepo;
    private final ModelMapper mapper;

    @Transactional
    public DeliveryResponseDTO recordDelivery(CreateDeliveryDTO dto) {
        Order order = orderRepo.findById(dto.getOrderId()).orElseThrow();
        Delivery delivery = Delivery.builder().order(order).status(DeliveryStatus.DELIVERED).build();
        deliveryRepo.save(delivery);
        dto.getItems().forEach(i -> {
            FoodItem fi = foodRepo.findById(i.getFoodItemId()).orElseThrow();
            DeliveryItem di = DeliveryItem.builder().delivery(delivery).foodItem(fi).quantity(i.getQuantity()).build();
            deliveryItemRepo.save(di);
            delivery.getItems().add(di);

            // Update or create inventory
            Inventory inv = inventoryRepo.findBySchoolAndFoodItem(order.getSchool(), fi)
                    .orElse(Inventory.builder().school(order.getSchool()).foodItem(fi)
                            .quantity(0.0).status(InventoryStatus.IN_STOCK).build());
            inv.setQuantity(inv.getQuantity() + i.getQuantity());
            inv.setStatus(inv.getQuantity() <= 0 ? InventoryStatus.OUT_OF_STOCK
                    : (inv.getQuantity() < 10 ? InventoryStatus.LOW_STOCK : InventoryStatus.IN_STOCK));
            inventoryRepo.save(inv);
        });
        deliveryRepo.save(delivery);
        DeliveryResponseDTO out = mapper.map(delivery, DeliveryResponseDTO.class);
        out.setOrderId(order.getId());
        return out;
    }
}
