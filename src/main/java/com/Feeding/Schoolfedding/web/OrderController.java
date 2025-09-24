package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Order;
import com.Feeding.Schoolfedding.dto.request.CreateOrderDTO;
import com.Feeding.Schoolfedding.dto.response.OrderResponseDTO;
import com.Feeding.Schoolfedding.repository.OrderRepository;
import com.Feeding.Schoolfedding.service.OrderWorkflowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController extends BasicCrudController<Order> {
    private final OrderWorkflowService service;
    public OrderController(OrderRepository repo, OrderWorkflowService service) {
        super(repo); this.service = service;
    }

    @PostMapping("/place")
    public OrderResponseDTO place(@Valid @RequestBody CreateOrderDTO dto) {
        return service.placeOrder(dto);
    }
}
