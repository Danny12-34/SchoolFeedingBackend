package com.Feeding.Schoolfedding.service;

import com.Feeding.Schoolfedding.domain.entity.Delivery;
import com.Feeding.Schoolfedding.domain.entity.DeliveryItem;
import com.Feeding.Schoolfedding.domain.entity.FoodItem;
import com.Feeding.Schoolfedding.domain.entity.Order;
import com.Feeding.Schoolfedding.domain.enums.DeliveryStatus;
import com.Feeding.Schoolfedding.dto.request.CreateDeliveryDTO;
import com.Feeding.Schoolfedding.repository.DeliveryRepository;
import com.Feeding.Schoolfedding.repository.FoodItemRepository;
import com.Feeding.Schoolfedding.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final OrderRepository orderRepository;
    private final FoodItemRepository foodItemRepository;

    @Transactional
    public Delivery createDelivery(CreateDeliveryDTO dto) {

        // Fetch order
        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Create delivery
        Delivery delivery = Delivery.builder()
                .order(order)
                .status(DeliveryStatus.valueOf(dto.getStatus()))
                .build();

        // Add items
        if (dto.getItems() != null) {
            dto.getItems().forEach(i -> {
                FoodItem foodItem = foodItemRepository.findById(i.getFoodItemId())
                        .orElseThrow(() -> new RuntimeException("FoodItem not found"));
                DeliveryItem item = DeliveryItem.builder()
                        .foodItem(foodItem)
                        .quantity(i.getQuantity())
                        .build();
                delivery.addItem(item); // sets delivery_id automatically
            });
        }

        return deliveryRepository.save(delivery);
    }

    // Retrieve all deliveries
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    // Retrieve delivery by ID
    public Delivery getDeliveryById(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));
    }

    // Optional: add update and delete methods
    @Transactional
    public Delivery updateDeliveryStatus(Long id, String status) {
        Delivery delivery = getDeliveryById(id);
        delivery.setStatus(DeliveryStatus.valueOf(status));
        return deliveryRepository.save(delivery);
    }

    @Transactional
    public void deleteDelivery(Long id) {
        Delivery delivery = getDeliveryById(id);
        deliveryRepository.delete(delivery);
    }
}
