package com.Feeding.Schoolfedding.service;

import com.Feeding.Schoolfedding.domain.entity.*;
import com.Feeding.Schoolfedding.domain.enums.OrderStatus;
import com.Feeding.Schoolfedding.dto.request.CreateOrderDTO;
import com.Feeding.Schoolfedding.dto.response.OrderResponseDTO;
import com.Feeding.Schoolfedding.repository.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderWorkflowService {
    private final SchoolRepository schoolRepo;
    private final SupplierRepository supplierRepo;
    private final FoodItemRepository foodRepo;
    private final RequestRepository requestRepo;
    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;
    private final ModelMapper mapper;

    @Transactional
    public OrderResponseDTO placeOrder(CreateOrderDTO dto) {
        School school = schoolRepo.findById(dto.getSchoolId()).orElseThrow();
        Supplier supplier = supplierRepo.findById(dto.getSupplierId()).orElseThrow();
        Order order = Order.builder()
                .school(school)
                .supplier(supplier)
                .status(OrderStatus.PLACED)
                .build();
        // if (dto.getSourceRequestId() != null) {
        //     Request req = requestRepo.findById(dto.getSourceRequestId()).orElseThrow();
        //     order.setSourceRequest(req);
        // }
        orderRepo.save(order);
        dto.getItems().forEach(i -> {
            FoodItem fi = foodRepo.findById(i.getFoodItemId()).orElseThrow();
            OrderItem oi = OrderItem.builder().order(order).foodItem(fi).quantity(i.getQuantity()).build();
            orderItemRepo.save(oi);
            order.getItems().add(oi);
        });
        orderRepo.save(order);
        OrderResponseDTO out = mapper.map(order, OrderResponseDTO.class);
        out.setSchoolId(order.getSchool().getId());
        out.setSupplierId(order.getSupplier().getId());
        // out.setSourceRequestId(order.getSourceRequest() == null ? null : order.getSourceRequest().getId());
        return out;
    }
}
