package com.Feeding.Schoolfedding.service;

import com.Feeding.Schoolfedding.domain.entity.*;
import com.Feeding.Schoolfedding.domain.enums.InventoryStatus;
import com.Feeding.Schoolfedding.dto.request.CreateDistributionDTO;
import com.Feeding.Schoolfedding.dto.response.DistributionResponseDTO;
import com.Feeding.Schoolfedding.repository.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DistributionWorkflowService {
    private final SchoolRepository schoolRepo;
    private final FoodItemRepository foodRepo;
    private final DistributionRepository distributionRepo;
    private final DistributionItemRepository distributionItemRepo;
    private final InventoryRepository inventoryRepo;
    private final ModelMapper mapper;

    @Transactional
    public DistributionResponseDTO distribute(CreateDistributionDTO dto) {
        School school = schoolRepo.findById(dto.getSchoolId()).orElseThrow();
        Distribution d = Distribution.builder().school(school).build();
        distributionRepo.save(d);
        dto.getItems().forEach(i -> {
            FoodItem fi = foodRepo.findById(i.getFoodItemId()).orElseThrow();

            // Decrement inventory for this school + item
            Inventory inv = inventoryRepo.findBySchoolAndFoodItem(school, fi).orElseThrow();
            inv.setQuantity(inv.getQuantity() - i.getQuantity());
            inv.setStatus(inv.getQuantity() <= 0 ? InventoryStatus.OUT_OF_STOCK
                    : (inv.getQuantity() < 10 ? InventoryStatus.LOW_STOCK : InventoryStatus.IN_STOCK));
            inventoryRepo.save(inv);

            DistributionItem di = DistributionItem.builder()
                    .distribution(d).foodItem(fi).mealType(i.getMealType()).quantity(i.getQuantity()).build();
            distributionItemRepo.save(di);
            d.getItems().add(di);
        });
        distributionRepo.save(d);
        DistributionResponseDTO out = mapper.map(d, DistributionResponseDTO.class);
        out.setSchoolId(school.getId());
        return out;
    }
}
